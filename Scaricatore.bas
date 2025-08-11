B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Service
Version=9.01
@EndOfDesignText@
#Region  Service Attributes 
	#StartAtBoot: False
#End Region

Sub Process_Globals
	Type DownloadData (link As String, tipo As String, posizione As String, timeout As Int, cache As Boolean)
	Public stascaricando As Boolean = False
	Private hascaricato As Boolean = True
	Private uao As Timer
	
	Public valore As String = ""
End Sub

Sub Service_Start (StartingIntent As Intent)
	'Service.StopAutomaticForeground 'Call this when the background task completes (if there is one)
End Sub

Public Sub Scarica(DownloadData As DownloadData, attivita As Object) As ResumableSub
	If stascaricando = True Then
		Log("Attendo il Download in Corso ...")
		Dim Timmy5 As Timer
		If Timmy5.IsInitialized = False Then Timmy5.Initialize("Timmy5", 100)
		
		Do While stascaricando = True
			Timmy5.Enabled = True
			Wait For Timmy5_Tick
			Timmy5.Enabled = False
		Loop
		Log("Fine dell'attesa!")
	End If
	
	stascaricando = True
	Log("hei")
	If DownloadData.timeout = 0 Then DownloadData.timeout = 10000
	
	Dim toreturn As String = ""
	If uao.IsInitialized = False Then uao.Initialize("uao", DownloadData.timeout)
	uao.Interval = DownloadData.timeout
	uao.Enabled = True
	
	Try
		Log("Scarico : " & DownloadData.link)
		Dim j As HttpJob
		j.Initialize("", Me)
		j.Download(DownloadData.link)
		j.GetRequest.Timeout = DownloadData.timeout
		
		hascaricato = False
		Dim Timmy10 As Timer
		If Timmy10.IsInitialized = False Then Timmy10.Initialize("Timmy10", 100)
		
		Do While hascaricato = False
			Timmy10.Enabled = True
			Wait For Timmy10_Tick
			Timmy10.Enabled = False
		Loop
		
		uao.Enabled = False
		
		If j.Success Then
			Select DownloadData.tipo
				Case "file"
					Try
						Dim position As String = File.DirInternal
						If DownloadData.cache Then position = File.DirInternalCache
						
						File.Delete(position, DownloadData.posizione)
						Dim OutStream As OutputStream
						OutStream = File.OpenOutput(position, DownloadData.posizione, False)
						File.Copy2(j.GetInputStream, OutStream)
						OutStream.Close
						
						toreturn = "ok"
					Catch
						Log(LastException)
						Log("Errore durante la copia del File: " & DownloadData.posizione)
					End Try
				Case "string"
					toreturn = j.GetString
			End Select
		End If
	Catch
		If uao.IsInitialized Then uao.Enabled = False
		Log(LastException)
		Log("Errore durante il Download del File: " & DownloadData.link)
	End Try
	
	j.Release
	
	If toreturn.Replace(" ", "").Trim = "" Then toreturn = ""
	valore = toreturn
	
	CallSubDelayed(attivita, "Scaricato")
	valore = ""
	
'	Dim Timmy15 As Timer
'	If Timmy15.IsInitialized = False Then Timmy15.Initialize("Timmy15", 100)
'		
'	Do While valore <> ""
'		Timmy15.Enabled = True
'		Wait For Timmy15_Tick
'		Timmy15.Enabled = False
'	Loop
    
	stascaricando = False
	Return toreturn
End Sub

Sub JobDone (job As HttpJob)
	hascaricato = True
	uao.Enabled = False
End Sub

Sub uao_Tick
	If hascaricato = False Then
		Log("Tempo scaduto per Downloader!")
		hascaricato = True
	End If
	
	uao.Enabled = False
End Sub