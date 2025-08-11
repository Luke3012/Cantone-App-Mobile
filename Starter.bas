B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Service
Version=8.3
@EndOfDesignText@
#Region  Service Attributes 
	#StartAtBoot: False
	#ExcludeFromLibrary: True
#End Region

Sub Process_Globals
	'Per Salvare le ultime selezioni..
	Public latestaction As String = "home"
	
	Type DownloadDataMio (link As String, tipo As String, posizione As String, timeout As Int, cache As Boolean, attivita As Object, attivitaname As String)
	Type AnimationData (CLV As CustomListView, Inizio As Int, Massimo As Int, tempoanimazione As Int, temposuccessivo As Int, inverso As Boolean)
	
	'Per Downloader
	Private j As HttpJob
	Public coda As List
	Private hascaricato As Boolean = True
	Private uao As Timer
	
	Private forzachiudi As Boolean = False
	
	Public infunzione As Boolean = False
	Public inchiusura As Boolean = False
End Sub

Sub Service_Create
	
End Sub

Sub Service_Start (StartingIntent As Intent)
	
End Sub

Sub Service_TaskRemoved
	'This event will be raised when the user removes the app from the recent apps list.
End Sub

'Return true to allow the OS default exceptions handler to handle the uncaught exception.
Sub Application_Error (Error As Exception, StackTrace As String) As Boolean
	Return True
End Sub

Sub Service_Destroy
    Log("Servizio Starter Arrestato.")
End Sub

#Region Downloader
Public Sub Scarica(dd As DownloadDataMio) As ResumableSub
	infunzione = True
	
	Try
		If coda.IsInitialized = False Then coda.Initialize
		
		If dd.timeout = 0 Then dd.timeout = 10000
		coda.Add(dd.link)
		
		If coda.IndexOf(dd.link) > 0 Then
			Log("Attendo il Download in Corso ... [" & coda.Get(0) & "]")
			
			Do While coda.IndexOf(dd.link) > 0
				Wait For (Sleepy(500, Null)) Complete
			Loop
			
			If forzachiudi Then
				forzachiusura
				Return ""
			End If
			If coda.IndexOf(dd.link) = -1 Then Return ""
		End If
		
		forzachiudi = False
		
		Dim toreturn As String = ""
		If uao.IsInitialized = False Then uao.Initialize("uao", dd.timeout)
		uao.Interval = dd.timeout
		uao.Enabled = True
		
		Try
			Log("Eseguo il Download di: " & dd.link)
			j.Initialize("", Me)
			j.Download(dd.link)
			j.GetRequest.Timeout = dd.timeout
			
			hascaricato = False
			
			Do While hascaricato = False
				Wait For (Sleepy(200, Null)) Complete
			Loop
			
			uao.Enabled = False
			
			If j.Success Then
				Select dd.tipo
					Case "file"
						Try
							Dim position As String = File.DirInternal
							If dd.cache Then position = File.DirInternalCache
							
							File.Delete(position, dd.posizione)
							Dim OutStream As OutputStream
							OutStream = File.OpenOutput(position, dd.posizione, False)
							File.Copy2(j.GetInputStream, OutStream)
							OutStream.Close
							
							toreturn = "ok"
						Catch
							Log(LastException)
							Log("Errore durante la copia del File: " & dd.posizione)
						End Try
					Case "string"
						toreturn = j.GetString
				End Select
			End If
		Catch
			If uao.IsInitialized Then uao.Enabled = False
			Log(LastException)
			Log("Errore durante il Download del File: " & dd.link)
		End Try
		
		j.Release
		
		If coda.Size > 0 Then
			If coda.Get(0) = dd.link Then coda.RemoveAt(0)
			Log("Rimosso dalla coda: " & dd.link)
		End If
		
		If dd.attivita <> Null Then
			If IsPaused(dd.attivita) And forzachiudi = False Then
				Log("Attività in pausa, attendo... [" & dd.link & "]")
				
				Do While IsPaused(dd.attivita) And forzachiudi = False
					Wait For (Sleepy(1000, Null)) Complete
				Loop
				
				Log("Attività ripristinata! [" & dd.link & "]")
			End If
		End If
		
		If forzachiudi Then
			forzachiusura
			Return ""
		End If
		
		Return toreturn
	Catch
		Log("Errore fatale del Servizio Download!")
		Log(LastException)
		
		Try
			If coda.IsInitialized Then
				If coda.IndexOf(dd.link) > -1 Then coda.RemoveAt(coda.IndexOf(dd.link))
			End If
		Catch
			Log("Errore di Rimozione di [" & dd.link & "] durante l'errore super fatale [Starter]")
			Log(LastException)
		End Try
	End Try
	
	Return ""
End Sub

Sub JobDone (job As HttpJob)
	hascaricato = True
	uao.Enabled = False
End Sub

Sub uao_Tick
	If hascaricato = False Then
		Log("Tempo scaduto per Downloader!")
		StopService(HttpUtils2Service)
		
		hascaricato = True
	End If
	
	uao.Enabled = False
End Sub

Sub Sleepy(ms As Long, Activity As Object) As ResumableSub
	infunzione = True
	
    Dim heiii As Timer
	heiii.Initialize("heiii", ms)
	
	If Activity <> Null Then
		heiii.Enabled = True
		Wait For (heiii) heiii_Tick
		heiii.Enabled = False
		heiii.Interval = 1000
		
		'Se i ms sono 501 allora la modalità speciale è attivata
		Do While IsPaused(Activity) And (forzachiudi = False Or ms = 501)
			heiii.Enabled = True
			Wait For (heiii) heiii_Tick
			heiii.Enabled = False
		Loop
	Else
		heiii.Enabled = True
		Wait For (heiii) heiii_Tick
		heiii.Enabled = False
	End If
	
    Return True
End Sub

Public Sub forzachiusura
	inchiusura = True
	Log("Forza la chiusura del servizio Starter...")
	
	forzachiudi = True
	Try
		j.Release
	Catch
		Log("Errore j.Release in forzachiusura [Servizio Starter]")
	End Try
	StopService(HttpUtils2Service)
	hascaricato = True
	uao.Enabled = False
	
	If coda.IsInitialized Then
		Do While coda.Size > 0 Or forzachiudi = False
			forzachiudi = True
			coda.Clear
			Wait For (Sleepy(200, Null)) Complete
		Loop
	End If
	
	infunzione = False
	
	inchiusura = False
End Sub
#End Region

#Region Animazione
'Imposta l'animazione per CLV
Public Sub AnimazioneCLV (ad As AnimationData, Activity As Object) As ResumableSub
	If ad.temposuccessivo = 0 Then ad.temposuccessivo = 100
	
	If ad.tempoanimazione = 0 Then ad.tempoanimazione = 400
	If ad.Inizio > 0 Then ad.Inizio = ad.Inizio - 1
	If ad.Inizio = 0 And ad.CLV.Size > 0 Then ad.Inizio = ad.CLV.FirstVisibleIndex
	If ad.Massimo = 0 And ad.CLV.Size > 0 Then ad.Massimo = (ad.CLV.LastVisibleIndex + 1) - ad.Inizio
	If (ad.Massimo + ad.Inizio) > ad.CLV.Size Then ad.Massimo = (ad.CLV.Size - ad.Inizio)
	
	For i = ad.Inizio To (ad.Massimo + ad.Inizio) - 1
		Try
			If ad.CLV.Size - 1 < i Then Exit
			
			Dim panel As B4XView = ad.CLV.GetPanel(i)
			panel.Visible = ad.inverso
		Catch
			Log(LastException)
			Log("Errore durante il primo passaggio di Animazione CLV")
		End Try
	Next
	
	Sleep(0)
	
	For i = ad.Inizio To (ad.Massimo + ad.Inizio) - 1
		Try
			If ad.CLV.Size - 1 < i Then Exit
			
			Dim panel As B4XView = ad.CLV.GetPanel(i)
			panel.SetVisibleAnimated(ad.tempoanimazione, Not(ad.inverso))
			Wait For (Sleepy(ad.temposuccessivo, Null)) Complete
		Catch
			Log(LastException)
			Log("Errore durante il secondo passaggio di Animazione CLV")
		End Try
	Next
	
	For i = ad.Inizio To (ad.Massimo + ad.Inizio) - 1
		Try
			If ad.CLV.Size - 1 < i Then Exit
			Dim panel As B4XView = ad.CLV.GetPanel(i)
			panel.Visible = Not(ad.inverso)
		Catch
			Log(LastException)
			Log("Errore durante il terzo passaggio di Animazione CLV")
		End Try
	Next
	
	If Activity <> Null Then
		If IsPaused(Activity) And forzachiudi = False Then
			Do While IsPaused(Activity)
				Wait For (Sleepy(1000, Null)) Complete
			Loop
		End If
	End If
	
	Return Null
End Sub
#End Region