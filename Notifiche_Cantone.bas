B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Service
Version=8.5
@EndOfDesignText@
#Region  Service Attributes 
	#StartAtBoot: True
#End Region

Sub Process_Globals
	Public startingintento As Boolean = False
	
	Dim icona As Bitmap = LoadBitmapResize(File.DirAssets, "logo_scuola_scontorn.png", 24dip, 24dip, False)
	Dim servicerunning As Boolean = False
	
	'Solo per testare
	Dim testmode As Boolean = False
End Sub

Sub Service_Create
	
End Sub

Public Sub ChangeCheck(Value As Boolean)
	Main.AlreadyChecking = Value
End Sub

Sub Service_Start (StartingIntent As Intent)
	If Codici.ReadCustomSettings("settings", "autorized") = "" Then 
		StopService(Me)
		Return
	End If
	
	If checkifstoporstart = True Then
		Service.StopAutomaticForeground
	 	Return
	End If
	 
	'Controlla se l'Utente vuole il Controllo solo con WiFi
	If Codici.ReadCustomSettings("settings", "onlywifi") = "true" Then
		Dim p As Phone
		If p.GetSettings ("wifi_on") = 1 Then 'Se il wifi è abilitato....
			If p.GetDataState = "DISCONNECTED" Then 'Vuol dire che il WiFi è connesso, ma il 4g no
				'Perfetto! Proseguiamoooo
			Else
				'Il WiFi è acceso ma non è connesso... Non fare niente...
				Service.StopAutomaticForeground
				Return
			End If
		Else
			'Il WiFi non è neanche accesooooo
		     Service.StopAutomaticForeground
		     Return
		End If
	End If
	
	If IsPaused(Main)And IsPaused(Visualizza) Then
		startingintento = False
		
		'Controllo Nuove Circolari
		If Codici.ReadCustomSettings("settings", "checkcircolari") = "true" Then
			Try
				Wait For(Scarica(Main.veryurl & "circolari?format=feed&type=rss&start=0")) Complete (Result As String)
				If Result <> "" Then
					Dim pages As List = Regex.split("<pubDate>", Result)
					parsing_testo(Result, pages.Size - 1)
				Else
					Log("Errore Caricamento Circolari!")
				End If
			Catch
				Log(LastException)
				Log("Errore durante il controllo delle Circolari -Servizio Notifiche")
			End Try
		End If
	
		'Controllo Nuovi Avvisi
		If Codici.ReadCustomSettings("settings", "checknotice") = "true" Then
			Try
				Wait For(Scarica(Main.veryurl & "avvisi?format=feed&type=rss&start=0")) Complete (Result As String)
				If Result <> "" Then
					Dim pages As List = Regex.split("<pubDate>", Result)
					parsing_avvisi(Result, pages.Size - 1)
				Else
					Log("Errore Caricamento Avvisi!")
				End If
			Catch
				Log(LastException)
				Log("Errore durante il controllo degli Avvisi -Servizio Notifiche")
			End Try
		End If
	
		'Controllo Nuove Notizie
		If Codici.ReadCustomSettings("settings", "checknotice") = "true" Then
			Try
				Wait For(Scarica(Main.veryurl & "?format=feed&type=rss&start=0")) Complete (Result As String)
				If Result <> "" Then
					Dim pages As List = Regex.split("<pubDate>", Result)
					parsing_notizie(Result, pages.Size - 1)
				Else
					Log("Errore Caricamento Notizie!")
				End If
			Catch
				Log(LastException)
				Log("Errore durante il controllo delle Notizie -Servizio Notifiche")
			End Try
		End If
	    
		'Controllo Nuovi Eventi
		If Codici.ReadCustomSettings("settings", "checkeventi") <> "false" Then
			Try
				Wait For(Scarica(Main.veryurl & "eventi/next-30/range.listevents/-")) Complete (Result As String)
				If Result <> "" Then
					parsing_eventi(Result)
				Else
					Log("Errore Caricamento Eventi!")
				End If
			Catch
				Log(LastException)
				Log("Errore durante il controllo degli Eventi -Servizio Notifiche")
			End Try
		End If
	End If
	
	Service.StopAutomaticForeground
End Sub

#Region ImpostaServizio
Sub Service_Destroy
	  servicerunning = False
	  File.Delete(File.DirInternal,"servizio")
      Log("Servizio Arrestato")
End Sub

Sub TimeToNextMinute As Long
	Dim lettura As String = Codici.ReadCustomSettings("settings", "checktime")
	If lettura = "" Then lettura = 60
	Log("Controllo Impostato tra " & lettura & " minuti")
	
	If testmode Then lettura = 0.1
	
	'Dim Ret As Long
	'Ret = DateTime.Now + (DateTime.TicksPerMinute * lettura)
	'Ret = Ret -(Ret Mod DateTime.TicksPerMinute)
	'Return Ret
	
	'Aggiorna il File di Testo
	Try
		File.WriteString(File.DirInternal, "servizio", File.ReadString(File.DirInternal,"servizio") + 1)
	Catch
		File.WriteString(File.DirInternal, "servizio", 1)
	End Try
	
	Return DateTime.Now + (lettura * 60) * 1000
End Sub

Public Sub RestartService
	Try
		CancelScheduledService(Me)
	Catch
		Log("Errore Riavvio Servizio Notifiche")
		Log(LastException)
	End Try
	
	checkifstoporstart
End Sub
Sub checkifstoporstart As Boolean
	If (Codici.ReadCustomSettings("settings", "checknotice") = "true" Or Codici.ReadCustomSettings("settings", "checkcircolari") = "true" Or Codici.ReadCustomSettings("settings", "checkeventi") = "true") And Codici.ReadCustomSettings("settings", "checknotifiche") <> "false" Then
	 If File.Exists(File.DirInternal,"servizio") Then
	 	Try
			If File.ReadString(File.DirInternal,"servizio") < 2 Then
			  	File.WriteString(File.DirInternal,"servizio","0")
			Else
				'Un servizio già esiste!!! Annulla tutto
				Log("Il servizio risulta già essere avviato!")
				Return True
			End If
		Catch
			Log("C'è stato un errore durante la configurazione del servizio in 'checkifstoporstart'")
			Log(LastException)
			
			File.WriteString(File.DirInternal,"servizio","0")
		End Try
	 Else
		  File.WriteString(File.DirInternal,"servizio","0")
	 End If
		  StartServiceAt(Null, TimeToNextMinute, True)
		  servicerunning = True
		  Return False
	Else
		StopAll
		Return True
	End If
End Sub
Sub StopAll
	Try
		CancelScheduledService(Me)
	Catch
		Log(LastException)
	End Try
	Try
		StopService(Me)
	Catch
		Log(LastException)
	End Try
End Sub
#End Region

#Region Circolari
Sub parsing_testo(testo_completo As String,numero_circolari As Int)
	Dim ultima As String
	Dim notifica As Boolean = False
	Dim readultime As List
	If readultime.IsInitialized = False Then readultime.initialize
	Dim scriviultime As List
	If scriviultime.IsInitialized = False Then scriviultime.initialize
	Try
		scriviultime.Clear
		readultime.Clear
	Catch
	End Try
	If File.Exists(File.DirInternal,"recentcircs") Then
		readultime = File.ReadList(File.DirInternal, "recentcircs")
		If testmode Then readultime.Set(0,"HEY!")
	End If

	For numero = 1 To 3
		Try
			Dim titolo As List = Regex.Split("<title>", testo_completo)
			Dim titolo2 As List = Regex.Split("</title>", titolo.get(numero + 1))
			Dim temptit As String = titolo2.Get(0)
			temptit = Codici.RimuoviACapo(temptit.Replace("&quot;",""""))
			If File.Exists(File.DirInternal,"recentcircs") Then
				If readultime.Get(numero - 1) <> temptit Then
					If numero = 1 Then 
						ultima = temptit
					End If
					notifica = True
				End If
			End If
			scriviultime.Add(temptit)
		Catch
			Log(LastException)
		End Try
	Next
	
        File.Delete(File.DirInternal,"recentcircs")
	    For numero = 0 To 2
			Try
				Dim TextWriter1 As TextWriter
				TextWriter1.Initialize(File.OpenOutput(File.DirInternal,"recentcircs", True))
				TextWriter1.WriteLine(scriviultime.Get(numero))
				TextWriter1.Close
			Catch
			    Log("Errore Aggiunta elemento a Circolari Recenti")
				Log(LastException)
			End Try
	    Next
		
	If notifica = True Then CreaNotifica(ultima, "Nuove Circolari Diponibili!", 1, "circolari")
	
	Service.StopAutomaticForeground
End Sub
#End Region

#Region Avvisi
Sub parsing_avvisi(testo_completo As String,numero_circolari As Int)
	Dim listtemp As List
	If listtemp.IsInitialized = False Then listtemp.Initialize
	Dim ultima As String
	Dim notifica As Boolean = False
	Dim readultime As List
	If readultime.IsInitialized = False Then readultime.initialize
	Try
		readultime.Clear
	Catch
	End Try
	If File.Exists(File.DirInternal,"ultimoavviso") Then
		readultime = File.ReadList(File.DirInternal, "ultimoavviso")
		If testmode Then readultime.Set(1,"HEY!")
	End If

		Try
		    Dim titolo As List = Regex.Split("<title>", testo_completo)
		    Dim titolo2 As List = Regex.Split("</title>", titolo.get(1 + 1))
			Dim temptit As String = titolo2.Get(0)
			temptit = Codici.RimuoviACapo(temptit.Replace("&quot;",""""))
	    	Dim data1 As List = Regex.Split("<pubDate>", testo_completo)
	    	Dim data2 As List = Regex.Split("\+", data1.get(1))
	    	Dim description1 As List = Regex.Split("<description>", testo_completo)
		    Dim description2 As List = Regex.Split("</description>", description1.get(1 + 1))
			
		    listtemp.AddAll(Array As String(temptit, Codici.TraduciDataRSS(data2.Get(0)), Codici.RimuoviACapo(Codici.OttieniDescrizione(description2.Get(0))), Codici.OttieniImmagine(description2.Get(0))))
			
			If File.Exists(File.DirInternal,"ultimoavviso") Then
			    If readultime.Get(1) <> Codici.TraduciDataRSS(data2.Get(0)) Then
					ultima = temptit
					notifica = True
				End If
			End If
			
			File.WriteList(File.DirInternal, "ultimoavviso", listtemp)
			listtemp.Clear
		Catch
			Log(LastException)
		End Try
	
		
	If notifica = True Then CreaNotifica(ultima, "Nuovo Avviso Disponibile!", 2, "avvisi")
	
	Service.StopAutomaticForeground
End Sub
#End Region

#Region Notizie
Sub parsing_notizie(testo_completo As String,numero_circolari As Int)
    Dim ultima As String
	Dim notifica As Boolean = False
	Dim readultime As List
	If readultime.IsInitialized = False Then readultime.initialize
	Try
		readultime.Clear
	Catch
	End Try

	Try
		If File.Exists(File.DirInternal,"RecentNotice") Then
			readultime = Regex.Split("\|", File.ReadString(File.DirInternal, "RecentNotice"))
			If testmode Then readultime.Set(1, "HEY!")
		End If
		
		For numero = 1 To numero_circolari
			Dim titolo As List = Regex.Split("<title>", testo_completo)
			Dim titolo2 As List = Regex.Split("</title>", titolo.get(numero + 1))
			Dim temptit As String = titolo2.Get(0)
			temptit = Codici.RimuoviACapo(temptit.Replace("&quot;",""""))
			Dim data1 As List = Regex.Split("<pubDate>", testo_completo)
			Dim data2 As List = Regex.Split("\+", data1.get(numero))
			Dim description1 As List = Regex.Split("<description>", testo_completo)
			Dim description2 As List = Regex.Split("</description>", description1.get(numero + 1))
			Dim link1 As List = Regex.Split("<link>", testo_completo)
			Dim link2 As List = Regex.Split("</link>", link1.get(numero + 1))
			Dim indirizzo As String = Codici.RimuoviACapo(link2.Get(0) & "|" & temptit & "|" & Codici.TraduciDataRSS(data2.Get(0)) & "|" & Codici.RimuoviACapo(Codici.OttieniDescrizione(description2.Get(0))))
			
			Dim linko As String = link2.Get(0)
			If linko.Contains("/circolari/") Or linko.Contains("/avvisi/") Then
				If numero < numero_circolari Then Continue
				If numero = numero_circolari Then Return
			End If
			
		    If File.Exists(File.DirInternal,"RecentNotice") Then
				If readultime.Get(1) <> temptit Then
					ultima = temptit
					notifica = True
					Exit
				Else
					Return
				End If
			Else
				Exit
			End If
		Next
		
		File.WriteString(File.DirInternal, "RecentNotice", indirizzo)
	Catch
		Log(LastException)
	End Try
		
	If notifica = True Then CreaNotifica(ultima, "Nuove Notizie Disponibili!", 3, "notizie")
	
	Service.StopAutomaticForeground
End Sub
#End Region

#Region Eventi
Sub parsing_eventi(testo_completo As String)
	Dim ultima As String = ""
	Dim notifica As Boolean = False
	Dim readultime As List
	If readultime.IsInitialized = False Then readultime.initialize
	Dim ultimieventi As List
	If ultimieventi.IsInitialized = False Then ultimieventi.Initialize
	Try
		readultime.Clear
	Catch
	End Try
	If File.Exists(File.DirInternal, "ultimieventi") Then
		readultime = File.ReadList(File.DirInternal, "ultimieventi")
		If testmode Then ultimieventi.Add("HEY!")
	End If
	
	Try
		Dim contenuto As List = Regex.Split("<td class=""ev_td_left"">", testo_completo)
		For i = 0 To contenuto.Size - 2
			Dim content As String = contenuto.Get(i + 1)
			Dim bah As List = Regex.Split("<li class='ev_td_li'", content)
			For a = 0 To bah.Size - 2
				Dim titolo As List = Regex.Split("<a class=""ev_link_row""", content)
				Dim titolo2 As List = Regex.Split("</a>", titolo.Get(1 + a))
				Dim temptit As String = Codici.RemoveTags("<" & titolo2.Get(0)).Trim
						
				'Aggiungi il Pannello Evento
				ultimieventi.Add(temptit)
			Next
		Next
		
		For i = 0 To ultimieventi.Size - 1
			If readultime.IndexOf(ultimieventi.Get(i)) = - 1 Then
				notifica = True
				ultima = ultimieventi.Get(i)
				Exit
			End If
		Next
		
		If testmode Then ultimieventi.RemoveAt(0)
		
		'Scrive il tutto su un File
		File.WriteList(File.DirInternal, "ultimieventi", ultimieventi)
	Catch
		Log(LastException)
		Log("Errore durante il caricamento degli Eventi! -Notifiche")
	End Try
	
	
	If notifica = True Then CreaNotifica(ultima, "Nuovi Eventi Disponibili!", 4, "eventinotifica")
	
	Service.StopAutomaticForeground
End Sub
#End Region

#Region Gestione
Sub CreaNotifica(testo As String, titolo As String, numnotifica As Int, tag As String)
	Dim n As NB6
	n.Initialize("default", Application.LabelName, "HIGH").AutoCancel(True).SmallIcon(icona)
	Dim cs As CSBuilder
	Dim title As Object = cs.Initialize.Append(titolo).PopAll
	Dim Content As Object = cs.Initialize.Bold.Append(testo).PopAll
	Dim largeIcon As Bitmap = LoadBitmapResize(File.DirAssets, "logo_scuola_scontorn.png", 256dip, 256dip, True)
	n.LargeIcon(largeIcon)
	n.BadgeIconType("SMALL").Number(1)
	n.ShowWhen(DateTime.Now)
	If IsPaused(Main) And IsPaused(Visualizza) Then
		n.Build(title, Content, tag, Main).Notify(numnotifica)
		Starter.latestaction = "home"
	End If
End Sub

Private Sub Scarica(link As String) As ResumableSub
	Dim dd As DownloadDataMio
	dd.link = link
	dd.tipo = "string"
	dd.posizione = ""
	dd.timeout = 10000
	dd.cache = False
	dd.attivita = Null
	dd.attivitaname = "Notifiche"
	
	Wait For (CallSub2(Starter, "Scarica", dd)) Complete (Value As String)
	Return Value
End Sub
#End Region