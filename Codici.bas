B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=8.5
@EndOfDesignText@
Sub Process_Globals
	Dim p As Phone
End Sub

Sub OttieniDescrizione(testo As String) As String
	Try
		testo = testo.Replace("<div>","<p>")
		testo = testo.Replace("</div>","</p>")
		testo = testo.Replace("&nbsp;","")
		Dim description1 As List = Regex.Split("<!\[CDATA\[", testo)
		Dim description2 As List = Regex.Split("\]\]>", description1.get(1))
		Dim description3 As List = Regex.Split("<p>", description2.get(0))
		Dim valore As String = ""
		For i = 0 To description3.Size - 1
			Dim description4 As List = Regex.Split("</p>", description3.Get(i))
			
			For y = 0 To description4.Size - 1
				'Controlla se sono presenti img src, non deve metterli nella descrizione
				Dim tempy As List = Regex.Split("<img src=""", description4.Get(y))
				If tempy.Size - 1 = 0 Then valore = valore & description4.Get(y)
			Next
			
		Next
		valore = RemoveTags(valore)
		Return valore.Trim
	Catch
		Log(LastException)
		Log("Errore Ottenimento descrizione Articolo: " & testo)
		Return "Nessuna descrizione disponibile per quest'articolo."
	End Try
End Sub

Sub OttieniImmagine(testo As String) As String
	Try
		testo = testo.Replace("<div>","<p>")
		testo = testo.Replace("</div>","</p>")
		Dim description1 As List = Regex.Split("<!\[CDATA\[", testo)
		Dim description2 As List = Regex.Split("\]\]>", description1.get(1))
		Dim description3 As List = Regex.Split("<p>", description2.get(0))
		Dim valore As String = ""
		For i = 0 To description3.Size - 1
			Dim description4 As List = Regex.Split("</p>", description3.Get(i))
			
			For y = 0 To description4.Size - 1
				'Controlla se sono presenti img src, non deve metterli nella descrizione
				Dim tempy As List = Regex.Split("<img src=""", description4.Get(y))
				If tempy.Size - 1 > 0 Then
					Dim ottenuto As List = Regex.Split("<img src=""", description4.Get(y))
					Dim tempy As List = Regex.Split(""" alt=""", ottenuto.Get(1))
					valore = tempy.Get(0)
					Return valore
					Exit
				End If
			Next
		Next
		
		Return valore
		
	Catch
		Log(LastException)
		Log("Errore Ottenimento immagine Articolo: " & testo)
		Return ""
	End Try
End Sub

Sub Rimuovi_Preferito(indirizzo As String)
	Dim dividi() As String = Regex.Split("\|",indirizzo)
	File.Delete(File.DirInternal, DetermineOfflineTitle(dividi(0)))
	
	Dim strLinea As List = File.ReadList(File.DirInternal,"favourites")
	For line = 1 To strLinea.Size
		Try
			If strLinea.Get(line - 1) = indirizzo Then
				strLinea.RemoveAt(line - 1)
				Try
					File.WriteList(File.DirInternal,"favourites", strLinea)
				Catch
					Log(LastException)
				End Try
			End If
		Catch
			Log("Errore durante la rimozione del Preferito")
			Log(LastException)
		End Try
	Next
	Return
End Sub

Sub Aggiungi_Preferito(indirizzo As String)
	If CheckPreferito(indirizzo) Then Return
	
	Dim TextWriter1 As TextWriter
	TextWriter1.Initialize(File.OpenOutput(File.DirInternal,"favourites", True))
	TextWriter1.WriteLine(indirizzo)
	TextWriter1.Close
End Sub

Sub DecodeVersion (versione As String) As String
	Dim versionw As String = Regex.Replace("\d",versione,"$0.")
	versionw = versionw.SubString2(0, versionw.Length -1)
	If versionw.EndsWith("0") Then versionw = versionw.SubString2(0, versionw.Length -2)
	Return versionw
End Sub

Sub CheckPreferito (indirizzo As String) As Boolean
	Dim hei As Boolean = False
	If File.Exists(File.DirInternal,"favourites") Then
		If File.ReadString(File.DirInternal,"favourites").Contains(indirizzo) Then hei = True
	End If
	
	Return hei
End Sub

Public Sub RemoveTags(Text As String) As String

	Text = Text.Replace("&nbsp;", CRLF)
	Dim Pattern, Replacement As String
	Dim m As Matcher

	Pattern = "<[^>]*>"
	Replacement = " "

	m = Regex.Matcher2(Pattern, Regex.CASE_INSENSITIVE, Text)

	Dim r As Reflector
    
	r.Target = m
    
	Return r.RunMethod2("replaceAll", Replacement, "java.lang.String")

End Sub

Sub TraduciDataRSS(Testo As String) As String
	'Iniziamo coi giorni
	Testo = Testo.Replace("Mon","Lunedì")
	Testo = Testo.Replace("Tue","Martedì")
	Testo = Testo.Replace("Wed","Mercoledì")
	Testo = Testo.Replace("Thu","Giovedì")
	Testo = Testo.Replace("Fri","Venerdì")
	Testo = Testo.Replace("Sat","Sabato")
	Testo = Testo.Replace("Sun","Domenica")
	
	Dim testi As List = Regex.Split(",", Testo)
	'Adesso coi Mesi
	Dim Test As String = testi.Get(1)
	Test = Test.Replace("Jan","Gennaio")
	Test = Test.Replace("Feb","Febbraio")
	Test = Test.Replace("Mar","Marzo")
	Test = Test.Replace("Apr","Aprile")
	Test = Test.Replace("May","Maggio")
	Test = Test.Replace("Jun","Giugno")
	Test = Test.Replace("Jul","Luglio")
	Test = Test.Replace("Aug","Agosto")
	Test = Test.Replace("Sep","Settembre")
	Test = Test.Replace("Oct","Ottobre")
	Test = Test.Replace("Nov","Novembre")
	Test = Test.Replace("Dec","Dicembre")
	
	Testo = testi.Get(0) & "," & Test
	Return Testo
End Sub

Sub DetermineOfflineTitle(url As String) As String
	Try
		url = url.Replace(Main.veryurl, "")
		Dim titolo As List = Regex.Split("/",url)
		If titolo.Size > 1 Then
			Dim titolo2 As List = Regex.Split("-",titolo.Get(1))
		Else
			Dim titolo2 As List = Regex.Split("-",titolo.Get(0))
		End If
		Return titolo2.Get(0) & ".html"
	Catch
		Log("Errore determinazione testo Offline!")
		Log(LastException)
		Return "errortitle.html"
	End Try
End Sub

Sub AddSeen (indirizzo As String) As Boolean
	'Aggiungi a Visualizzati
	If File.Exists(File.DirInternal,"seen") = True Then
		Dim strLinea As List = File.ReadList(File.DirInternal,"seen")
		For line = 1 To strLinea.Size
			If strLinea.Get(line - 1) = indirizzo Then Return False
		Next
	End If
	Dim TextWriter1 As TextWriter
	TextWriter1.Initialize(File.OpenOutput(File.DirInternal,"seen", True))
	TextWriter1.WriteLine(indirizzo)
	TextWriter1.Close
	Return True
End Sub

Sub ReadCustomSettings (settingfile As String, setting As String) As String
	If settingfile = "" Then settingfile = "settings"
	Try
		If File.Exists(File.DirInternal, settingfile) Then
			If setting.Replace(" ", "") = "" Then
				Return File.ReadString(File.DirInternal, settingfile)
			Else
				Dim strLinea As List = File.ReadList(File.DirInternal, settingfile)
				For line = 0 To strLinea.Size - 1
					Dim letta As String = strLinea.Get(line)
					If letta.Contains(setting & "=") Then
						Return letta.Replace(setting & "=", "").Trim
					End If
				Next
			End If
		End If
	Catch
		Log(LastException)
		Log("Errore lettura Impostazioni!")
	End Try
	
	Return ""
End Sub

Sub WriteCustomSettings (settingfile As String, setting As String, valore As String) As Boolean
	If settingfile = "" Then settingfile = "settings"
	Dim ueue As List
	If ueue.IsInitialized = False Then ueue.Initialize
	If File.Exists(File.DirInternal, settingfile) Then
		ueue = File.ReadList(File.DirInternal, settingfile)
		For line = 0 To ueue.Size - 1
			Dim letta As String = ueue.Get(line)
			If letta.Contains(setting & "=") Then
				If letta = setting & "=" & valore Then Return True
				ueue.Set(line, setting & "=" & valore)
				File.WriteList(File.DirInternal, settingfile, ueue)
                Return True
			End If
		Next
	End If
	ueue.Add(setting & "=" & valore)
	File.WriteList(File.DirInternal, settingfile, ueue)
	Return True
End Sub

Sub DeleteCustomSettings (settingfile As String, setting As String) As Boolean
	If settingfile = "" Then settingfile = "settings"
	If File.Exists(File.DirInternal, settingfile) = False Then Return False
	Dim hei As List = File.ReadList(File.DirInternal, settingfile)
	For line = 0 To hei.Size - 1
		Dim letta As String = hei.Get(line)
		If letta.Contains(setting & "=") Then
			hei.RemoveAt(line)
			File.WriteList(File.DirInternal, settingfile, hei)
			Return True
		End If
	Next
	Return False
End Sub

'Dopo aggiornamento del cambiamento delle impostazioni, controlla le cose
Sub CheckRequisiti As Boolean
	If ReadCustomSettings("settings", "autorized") = "true" Then Return False
	
	Dim ue As String = ReadCustomSettings("settings", "lchange")
	If ue = "" Then ue = Application.VersionCode
	
	'Qui partono i controlli dopo un aggiornamento
	If ue = Application.VersionCode Then Return True
		If ue < 255 Then
			If ReadCustomSettings("settings", "actionuno") = "" Then WriteCustomSettings("settings", "actionuno", "impostazioni")
			If ReadCustomSettings("settings", "actiondue") = "" Then WriteCustomSettings("settings", "actiondue", "orario")
			If ReadCustomSettings("settings", "actiontre") = "" Then WriteCustomSettings("settings", "actiontre", "informazioni")
		End If
		If ue < 264 Then
			Msgbox("Per poter applicare le modifiche dell'ultimo Aggiornamento è stato necessario dover resettare i preferiti e la cronologia delle visualizzazioni, clicca OK per proseguire.", "Avviso")
			File.Delete(File.DirInternal,"favourites")
			File.Delete(File.DirInternal,"seen")
			WriteCustomSettings("settings", "checkeventi", "true")
			WriteCustomSettings("settings", "checknotifiche", "true")
		End If
		If ue < 265 Then
			If File.Exists(File.DirInternal, "prof.xls") Then WriteCustomSettings("", "orarisize", File.Size(File.DirInternal, "prof.xls"))
		    File.Delete(File.DirInternal, "ultimieventi")
		End If
		If ue < 286 Then File.Delete(File.DirInternal, "RecentNotice")
		If ue < 290 Then
			File.Delete(File.DirInternal, "prof.xls")
		    WriteCustomSettings("", "orarisize", "0")
		End If
		
	Return True
End Sub

Sub SetStatusBarColor(clr As Int, Act As Activity)
	If p.SdkVersion >= 21 Then
		Dim jo As JavaObject
		jo.InitializeContext
		Dim window As JavaObject = jo.RunMethodJO("getWindow", Null)
		window.RunMethod("addFlags", Array (0x80000000))
		window.RunMethod("clearFlags", Array (0x04000000))
		window.RunMethod("setStatusBarColor", Array(clr))
	End If
	If p.SdkVersion >= 23 Then
		jo = Act
		jo.RunMethod("setSystemUiVisibility", Array(8192)) 'SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
	End If
End Sub

Sub DaSezioneaIcona(icona As String) As Char
	If icona = "impostazioni" Or icona = "1" Then Return Chr(0xE8B8)
	If icona = "orario" Or icona = "2" Then Return Chr(0xE916)
	If icona = "informazioni" Or icona = "3" Then Return Chr(0xE887)
	If icona = "avvisi" Or icona = "4" Then Return Chr(0xE7F7)
	If icona = "circolari" Or icona = "5" Then Return Chr(0xE873)
	If icona = "notizie" Or icona = "6" Then Return Chr(0xE8B0)
	If icona = "preferiti" Or icona = "7" Then Return Chr(0xE866)
	If icona = "ricerca" Or icona = "8" Then Return Chr(0xE8B6)
	If icona = "ricarica" Or icona = "9" Then Return Chr(0xE5D5)
	If icona = "pannello" Or icona = "10" Then Return Chr(0xE0B8)
	If icona = "niente" Or icona = "11" Then Return Chr(0xE644)
	If icona = "aggiungi" Then Return Chr(0xE148)
	
	Return ""
End Sub

Sub DaSezioneaTitolo(icona As String) As String
	If icona = "impostazioni" Or icona = "1" Then Return "Impostazioni"
	If icona = "orario" Or icona = "2" Then Return "Orario"
	If icona = "informazioni" Or icona = "3" Then Return "Informazioni"
	If icona = "avvisi" Or icona = "4" Then Return "Avvisi"
	If icona = "circolari" Or icona = "5" Then Return "Circolari"
	If icona = "notizie" Or icona = "6" Then Return "Notizie"
	If icona = "preferiti" Or icona = "7" Then Return "Preferiti"
	If icona = "ricerca" Or icona = "8" Then Return "Ricerca"
	If icona = "ricarica" Or icona = "9" Then Return "Ricarica"
	If icona = "pannello" Or icona = "10" Then Return "Pannello"
	If icona = "niente" Or icona = "11" Then Return ""
	If icona = "aggiungi" Then Return "Aggiungi"
	
	Return ""
End Sub

Sub AdattaTesto(oggetto As B4XView, testo As String) As Int
	Dim su As StringUtils
	
	Do While su.MeasureMultilineTextHeight(oggetto, testo) > oggetto.Height
		oggetto.TextSize = oggetto.TextSize - 1
	Loop
	
	Return oggetto.textSize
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

Sub RimuoviACapo(Testo As String) As String
	Testo = Testo.Trim
	Testo = Testo.Replace(CRLF, "")
	Testo = Testo.Replace(Chr(10), " ")
	Testo = Testo.Replace(Chr(13), " ")
	
	Return Testo
End Sub

Sub FreezeOrientation
	Dim Orient As Int
	Select GetOrientation
		Case 0
			Orient = 1            'Portrait
		Case 1
			Orient = 0            'Landscape
		Case 2
			Orient = 9            'Reverse Portrait
		Case 3
			Orient = 8            'Reverse Landscape
	End Select
	p.SetScreenOrientation(Orient)
End Sub

Sub GetOrientation As Int
	Dim r As Reflector
	r.Target = r.GetContext
	r.Target = r.RunMethod2("getSystemService", "window", "java.lang.String")
	r.Target = r.RunMethod("getDefaultDisplay")
	Return r.RunMethod("getRotation")
End Sub

Sub ReleaseOrientation
	p.SetScreenOrientation(-1)
End Sub