B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Activity
Version=8.3
@EndOfDesignText@
#Region  Activity Attributes 
	#FullScreen: False
	#IncludeTitle: True
#End Region

Sub Process_Globals
	Private xui As XUI
End Sub



Sub Globals
	Dim sf As StringFunctions
	sf.Initialize
    Dim indirizzi As List
    Dim page As Int = 1
	Dim url As String = "https://www.cantone.gov.it/circolari?format=feed&type=rss&start=" & page
	Private CLV1 As CustomListView
	'Private ImageView1 As B4XView
	Private lblTitle As B4XView
	Private lblAction1 As Label
	Private lblAction2 As Label
	Private lblDate As Label
End Sub

Sub Activity_Create(FirstTime As Boolean)
	Activity.LoadLayout("ListaCirc")
    get_elenco_circolari
End Sub

Sub get_elenco_circolari
	ProgressDialogShow("Caricamento in Corso...")
	Dim j As HttpJob
	j.Initialize("",Me)
	j.Download(url)
	wait for (j) jobdone(j As HttpJob)
	If j.Success Then
		Dim pages As List = sf.split(j.GetString, "<pubDate>")
		parsing_testo(j.getstring,pages.Size - 1)
	End If
	j.release
	ProgressDialogHide
End Sub

Sub parsing_testo(testo_completo As String,numero_circolari As Int)
	For numero = 1 To numero_circolari
		Try
		Dim titolo As List = sf.Split(testo_completo, "</title>")
		Dim titolo2 As List = sf.Split(titolo.get(numero + 2), "<title>")
		Dim data1 As List = sf.Split(testo_completo, "\+")
	    Dim data2 As List = sf.Split(data1.get(numero + 1), "<pubDate>")
		'ListView1.AddTwoLines(titolo2.get(1),data2.Get(1))
			CLV1.Add(CreateItem(CLV1.AsView.Width, titolo2.get(1),data2.Get(1)), "")
		Catch
	    End Try
	Next
End Sub

Private Sub CreateItem(Width As Int, Title As String, IDate As String) As Panel
	Dim p As B4XView = xui.CreatePanel("")
	Dim height As Int = 140dip
	If GetDeviceLayoutValues.ApproximateScreenSize < 4.5 Then height = height + 30
	p.SetLayoutAnimated(0, 0, 0, Width, height)
	p.LoadLayout("Card1")
	
	lblTitle.Text = Title
	lblDate.text = IDate
	lblAction1.Text = "Visualizza"
	lblAction2.Text = "Agg. Preferiti"
	SetColorStateList(lblAction1, xui.Color_LightGray, lblAction1.TextColor)
	SetColorStateList(lblAction2, xui.Color_LightGray, lblAction2.TextColor)
	'ImageView1.SetBitmap(xui.LoadBitmapResize(File.DirAssets, Image, ImageView1.Width, ImageView1.Height, True))
	Return p
End Sub

Sub lblAction1_Click
	Dim index As Int = CLV1.GetItemFromView(Sender)
	Msgbox($"Action 1 clicked. Index: ${index}"$, "")
End Sub

Sub lblAction2_Click
	Dim index As Int = CLV1.GetItemFromView(Sender)
	Msgbox($"Action 2 clicked. Index: ${index}"$, "")
End Sub

Sub SetColorStateList(Btn As Label,Pressed As Int,Enabled As Int)
	Dim States(2,1) As Int
	States(0,0) = 16842919    'Pressed
	States(1,0) = 16842910    'Enabled
	Dim CSL As JavaObject
	CSL.InitializeNewInstance("android.content.res.ColorStateList",Array(States,Array As Int(Pressed, Enabled)))
	Dim B1 As JavaObject = Btn
	B1.RunMethod("setTextColor",Array As Object(CSL))
End Sub

Sub Activity_Resume

End Sub

Sub Activity_Pause (UserClosed As Boolean)

End Sub
