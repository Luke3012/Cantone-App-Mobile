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
	Public urlw As String
	Public title As String
	Public indirizzo As String
End Sub

Sub Globals
	Private ViewPanel As Panel
	Private WebBig As WebView
	Private DSBottomNavigationView1 As DSBottomNavigationView
	Private xml As XmlLayoutBuilder
	Private ArticleTitle As Label
	Private WebView1 As WebView
	Private WebView2 As WebView
	Private Immagine As Panel
	
	Private content As String
	Private allegato As String
	Private temp As String
	Private imgtemp As String
	Private imgtemp2 As String
	Private dadire As String
	Private allegatodaagg As String
	
	Dim WebViewExtras As WebViewExtras
	Dim WebViewExtras2 As WebViewExtras
	Private CLV As CustomListView
	Private TitlePanel As Panel
	Private WebView1Panel As Panel
	Private WebView2Panel As Panel
	Private ImagePanel As Panel
	
	Private PanelFav As Panel
	Private LabelFav As Label
	Private lblAction2 As Label
	
	Private Loading As ProgressBar
	
	'Dim dlg As JSSimpleArcDialog
	
	Dim PanelLoading As Panel
	Dim LoadingAnimation As ProgressBar
	Dim LoadingText As Label
	
	Dim hofatto As Boolean = True
	
	Dim animating As Boolean = False
	Dim annulla As Boolean = False
	
	'Determina se l'immagine va messa nell'intestazione
	Dim extimg As Boolean = False
	
	'Se stava mostrando dialogo
	Private latestdialog As String = ""
End Sub

Sub Activity_Create(FirstTime As Boolean)
	hofatto = True
	animating = True
	annulla = False
	
    Activity.LoadLayout("ShowArticle")
	Codici.SetStatusBarColor(Colors.White, Activity)
	ArticleTitle.Text = title
	CLV.AsView.Height = 100%y
	
	'Inizializza Componenti
	ImagePanel.RemoveView
	
	'Per TitlePanel
	Dim su As StringUtils
    If ArticleTitle.Height < su.MeasureMultilineTextHeight(ArticleTitle,ArticleTitle.Text) Then
		Dim diff As Int = su.MeasureMultilineTextHeight(ArticleTitle,ArticleTitle.Text) - ArticleTitle.height
		ArticleTitle.Height = su.MeasureMultilineTextHeight(ArticleTitle,ArticleTitle.Text)
		Dim Panelboh As Panel = ArticleTitle.Parent
		Panelboh.Height = diff + Panelboh.height
		TitlePanel.Height = diff + TitlePanel.Height
	End If
	AddItem(TitlePanel)
	
	Dim xui As XUI
	Codici.SetColorStateList(lblAction2, xui.Color_LightGray, lblAction2.TextColor)
	
'	Anima il tutto, risolve per il doppio caricamento
	Dim ad As AnimationData
	ad.CLV = CLV
	ad.tempoanimazione = 50
	ad.temposuccessivo = 50
	ad.Inizio = 0
	'Metto 1 al posto di 2, così da rendere il riquadro immagine invisibile
	ad.Massimo = 1
 	Wait For (CallSub3(Starter, "AnimazioneCLV", ad, Me)) Complete
	
    If File.Exists(File.DirInternal, Codici.DetermineOfflineTitle(urlw)) = False Then
		Parse_pagina
	Else
		Dim pages As List = Regex.split("<div itemprop=""articleBody"">", File.ReadString(File.DirInternal,Codici.DetermineOfflineTitle(urlw)))
		parsing_testo(File.ReadString(File.DirInternal,Codici.DetermineOfflineTitle(urlw)), pages.Size - 1)
	End If
	
	animating = False
End Sub

Sub AddItem(Pannello As Panel)
	Pannello.RemoveView
	CLV.Add(Pannello, "")
	Pannello.Visible = True
End Sub

Sub PanelLoadingShow(Show As Boolean, Testo As String)
	If Show = True Then
		If PanelLoading.Visible = False Then
			PanelLoading.Visible = True
			PanelLoading.Height = 100%y
			PanelLoading.Width = 100%x
			PanelLoading.BringToFront
			PanelLoading.LoadLayout("LoadingView")
'			Dim config As JSArcConfiguration
'			config.Initialize
'			config.LoaderStyle = config.STYLE_COMPLETE_ARC
'			config.Colors = Array As Int(0xFFE91E63, 0xFF3F51B5, 0xFF9C27B0, 0xFFFFC107, 0xFFF44336, 0xFF4CAF50, 0xFF03A9F4)
'			LoadingAnimation.refreshArcLoaderDrawable(config)
		End If
		If Testo <> "" Then LoadingText.Text = Testo
	Else
		PanelLoading.Visible = False
		PanelLoading.SendToBack
		PanelLoading.RemoveView
	End If
End Sub

Sub DSBottomNavigationView1_NavigationItemSelected(MenuItem As ACMenuItem)
	
	If MenuItem.Id = 1 Then
		If ViewPanel.Visible = True Then
			CLV.AsView.BringToFront
			ViewPanel.Visible = False
		Else
			Activity.Finish
		End If
	Else If MenuItem.Id = 2 Then
		If ViewPanel.Visible = True Then
			CLV.AsView.BringToFront
			ViewPanel.Visible = False
		Else
			'WebBig.LoadUrl("file://" & File.Combine(File.DirInternal, "htmltemp"))
			ViewPanel.Visible = True
			ViewPanel.BringToFront
		End If
	Else If MenuItem.Id = 3 Then
		Dim in As Intent
		in.Initialize(in.ACTION_SEND, "")
		in.PutExtra("android.intent.extra.TEXT", urlw.Trim & CRLF & CRLF & dadire.Trim)
		in.SetType("text/plain")
		in.WrapAsIntentChooser("Condividi Tramite ...")
		StartActivity(in)
	End If
	
End Sub

Sub Parse_pagina
	PanelLoadingShow(True, "")
    
	Wait For(Scarica(urlw, "string", "", 0, False)) Complete (Result As String)
	If Result <> "" Then
		If annulla Then
			Activity.Finish
			Return
		End If
		
		Dim pages As List = Regex.split("<div itemprop=""articleBody"">", Result)
		parsing_testo(Result, pages.Size - 1)
	Else
		If annulla = False Then Main.errortype = "connessione"
	    Activity.Finish
	End If
End Sub

Sub parsing_testo(testo As String,numero As Int)
	animating = True
	
	Try
		Dim contenuto As List = Regex.Split("</head>", testo)
		Dim titolo As List = Regex.Split("<div itemprop=""articleBody"">", testo)
		Dim titolo2 As List = Regex.Split("</div></div></div></div></div></main>", titolo.get(numero))
		content = titolo2.get(0)
		content = "<div itemprop=""articleBody"">" & content
		content = content.Replace("src=""/web/", "src=""" & Main.veryurl)
		content = content.Replace("href=""/web/", "href=""" & Main.veryurl)
		Dim uno As List = Regex.Split("<div class=""attachmentsContainer"">", content)
		Dim uno2 As List = Regex.Split("</div>	</div>", uno.get(numero))
		allegato = "<div class=""attachmentsContainer"">" & uno2.get(0) & "</div> </div>"
		Dim due As List = Regex.Split("<div itemprop=""articleBody"">", content)
		Dim due2 As List = Regex.Split("<div class=""attachmentsContainer"">", due.get(numero))
		temp = due2.get(0)
		Dim tempy As List = Regex.Split("<img src=""", temp)
		If tempy.Size >= numero + 1 Then
			Dim tre As List = Regex.Split("<img src=""", temp)
			Dim tre2 As List = Regex.Split(""" alt=""", tre.get(numero))
			imgtemp = tre2.get(0)
			Dim quattro As List = Regex.Split("<img src=""", temp)
			Dim quattro2 As List = Regex.Split(" />", quattro.get(numero)) '</div>
			imgtemp2 = quattro2.get(0)
			If File.Exists(File.DirInternalCache, "immaginecache") = True Then File.Delete(File.DirInternalCache, "immaginecache")
			If imgtemp.ToLowerCase.Contains("intestaz") Then
				AddItem(ImagePanel)
				AdattaImmagine(File.DirAssets, "intestazione_grey_small.png")
				ScaricaImmagine(imgtemp)
				temp = temp.Replace("<img src=""" & imgtemp2 & " />", "")
			Else
				extimg = True
			End If
	    End If
		Dim adding As String = ""
		If temp.Contains("<div class=""marked-block-light"">") = False Then adding = adding & "<div class=""marked-block-light"">"
		content = contenuto.Get(0) & "</head> <body> " & adding & temp & " </div>  </body></html>"
		
		'Adesso calcola il link da sostituire col css integrato
		If content.Contains("""https://www.cantone.edu.it/web/templates/zhong/zf/assets/css/min/main.css?zf-v=4.0.0""") Then
			content = content.Replace("""https://www.cantone.edu.it/web/templates/zhong/zf/assets/css/min/main.css?zf-v=4.0.0""", "ue.css")
		Else If content.Contains("main.css") Then
			Try
				Dim split0 As List = Regex.Split("main.css", content)
				Dim split1 As List = Regex.Split("<link rel=""stylesheet"" type=""text/css"" href=""" & Main.veryurl, split0.Get(0))
				Dim split2 As List = Regex.Split("""", split0.Get(1))
				content = content.Replace("href=""" & Main.veryurl & split1.Get(1) & "main.css" & split2.Get(0) & """", "href=ue.css")
				Log("Contenuto CSS Sostituito: href=""" & Main.veryurl & split1.Get(1) & "main.css" & split2.Get(0) & """")
			Catch
				Log(LastException)
				Log("Errore sostituzione del link main.css (in modalità manuale)")
			End Try
		End If
		
		File.WriteString(File.DirInternal, "htmltemp.html", content)
		File.Copy(File.DirAssets, "ue.css", File.DirInternal, "ue.css")
		
		temp = temp.Replace("><","> <")
		temp = temp.Replace("> ",">")
		temp = temp.Replace("<"," <")
		dadire = Codici.RemoveTags(temp)
		allegatodaagg = allegato
		temp = "</head><body> <div itemprop=""articleBody""> " & allegato & "</div></body></html>"
		
		If dadire.Trim.Replace(" ", "") <> "" Or extimg = True Then
			AddItem(WebView1Panel)
			WebView1.LoadUrl("file://" & File.Combine(File.DirInternal, "htmltemp.html"))
			hofatto = False
			Do While hofatto = False
				Wait For (CallSub3(Starter, "Sleepy", 100, Me)) Complete
			Loop
			
			If annulla Then
				Activity.Finish
				Return
			End If
		Else
			WebView1.Visible = False
			WebView1Panel.RemoveView
		End If
		
		PanelLoadingShow(True, "Adatto il contenuto ...")
		
		allegato = allegato.Replace("><","> <")
		allegato = allegato.Replace("> ",">")
		allegato = allegato.Replace("<"," <")
		allegato = Codici.RemoveTags(allegato)
		allegato = RTrimSpaces(allegato)
		If allegato.Trim.Replace(" ", "") = "" Then
			WebView2.Visible = False
			WebView2Panel.RemoveView
			
			'Controlla se è vuota completamente
			If dadire.Trim.Replace(" ", "") = "" And extimg = False Then
				Main.errortype = "vuoto"
				Activity.Finish
				Return
			End If
		Else
			AddItem(WebView2Panel)
			WebView2.LoadHtml(temp)
			hofatto = False
			Do While hofatto = False
				Wait For (CallSub3(Starter, "Sleepy", 100, Me)) Complete
			Loop
			
			If annulla Then
		        Activity.Finish
				Return
			End If
		End If
		
		File.WriteString(File.DirInternal, "htmltemp.html", content & allegatodaagg)
		WebBig.LoadUrl("file://" & File.Combine(File.DirInternal, "htmltemp.html"))
		
		ImpostaPreferiti
	Catch
		Log(LastException)
		Main.errortype = "generico"
		Activity.Finish
	End Try
End Sub

Sub WebView1_PageFinished (url As String)
	If annulla Then
		hofatto = True
		Return
	End If
	
	WebViewExtras.Initialize(WebView1)
	Sleep(100)
	
	Dim boh1 As Panel = WebView1.Parent
	Dim boh2 As Panel = boh1.Parent
	
	Dim altezza As Int = (WebViewExtras.GetContentHeight * WebViewExtras.GetScale) + 18dip
	Log("Altezza WebView1 " & altezza)
	boh2.Height = altezza
	boh1.height = altezza
	WebView1.Height = altezza
	CLV.ResizeItem(CLV.Size - 1, boh2.Height + 24dip)
	
	hofatto = True
End Sub

Sub WebView2_PageFinished (url As String)
	If annulla Then
		hofatto = True
		Return
	End If
	
	WebViewExtras2.Initialize(WebView2)
	Sleep(100)
	
	Dim boh1 As Panel = WebView2.Parent
	Dim boh2 As Panel = boh1.Parent
	
	Dim altezza As Int = WebViewExtras2.GetContentHeight * WebViewExtras2.GetScale + 18dip
	Log("Altezza WebView2 " & altezza)
	boh2.Height = altezza
	boh1.height = altezza
	WebView2.Height = altezza
	CLV.ResizeItem(CLV.Size - 1, boh2.Height + 24dip)
	
	hofatto = True
End Sub

Sub RTrimSpaces(s As String) As String
	Dim i As Int

	For i = s.Length - 1 To 0 Step -1
		If s.CharAt(i) <> " " Then Exit
	Next
	
	Return s.SubString2(0, i + 1)
End Sub

Sub ScaricaImmagine(imagepath As String)
	Loading.Visible = True
    
	Wait For(Scarica(imagepath, "file", "immaginecache", 0, True)) Complete (Result As String)
	If Result <> "" Then
		AdattaImmagine(File.DirInternalCache, "immaginecache")
	Else
		Log("Errore Caricamento Immagine!")
	End If
	
	Loading.Visible = False
End Sub

Sub AdattaImmagine(Path As String, imm As String)
	Try
		Dim diff As Int = Immagine.Height
		Dim bg As Bitmap = LoadBitmapResize(Path, imm, Immagine.Width, Immagine.Height, True)
		Immagine.SetBackgroundImage(bg).Gravity = Gravity.CENTER
		diff = diff - bg.Height
		Immagine.Height = Immagine.Height - diff
		ImagePanel.Height = ImagePanel.Height - diff
		ImagePanel.RemoveView
		CLV.ReplaceAt(1, ImagePanel, ImagePanel.Height, "")
		
		Loading.Left = (Immagine.Width / 2) - (Loading.Width / 2)
		Loading.Top = (Immagine.Height / 2) - (Loading.Height / 2)
	Catch
		Log("[Visualizza] Errore durante l'Adattamento dell'immagine!")
		Log(LastException)
	End Try
End Sub

Sub Activity_Resume
	'Controlla se il testo è quello
	If title <> ArticleTitle.Text Then
		Main.errortype = "pausa"
		Activity.Finish
	End If
	
	'Risolve un errore in caso l'applicazione venga messa in pausa
	If hofatto = False Then
		If (dadire.Trim.Replace(" ", "") <> "" Or extimg = True) And WebViewExtras.IsInitialized = False Then
			WebView1.LoadUrl("file://" & File.Combine(File.DirInternal, "htmltemp.html"))
			Return
		End If
		If allegato.Trim.Replace(" ", "") <> "" And WebViewExtras2.IsInitialized = False Then WebView2.LoadHtml(temp)
	End If
	
	'Controlla se il dialog era in corso
	If latestdialog <> "" Then Caricamento(latestdialog)
End Sub

Sub Activity_Pause (UserClosed As Boolean)
	
End Sub

Sub Activity_KeyPress (KeyCode As Int) As Boolean
	If KeyCode = KeyCodes.KEYCODE_BACK Then
		If ViewPanel.Visible Then
			DSBottomNavigationView1.CheckedItem = 1
			Return True
		End If
		
		If annulla = False And (Starter.coda.IndexOf(urlw) <> -1 Or hofatto = False) Then
			annulla = True
			PanelLoadingShow(True, "Annullo ...")
		
			If Starter.coda.IndexOf(urlw) <> -1 Then Starter.coda.RemoveAt(Starter.coda.IndexOf(urlw))
			Return True
		End If
		
		If animating Or PanelLoading.Visible Then Return True
	End If
	
	Return False
End Sub

Sub WebView1_OverrideUrl (url1 As String) As Boolean
	ScegliLettore(url1)
	Return True
End Sub
Sub WebView2_OverrideUrl (url2 As String) As Boolean
	ScegliLettore(url2)
	Return True
End Sub
Sub WebBig_OverrideUrl (url3 As String) As Boolean
	ScegliLettore(url3)
	Return True
End Sub

Sub ScegliLettore(urli As String)
	If urli.Contains(".pdf") Then
		Try
			Dim i As Intent
			i.Initialize(i.ACTION_VIEW, urli)
			i.SetType("application/pdf")
			StartActivity(i)
			Return
		Catch
			Log("Tentativo di apertura " & urli & " fallito! (PDF) Provo col Secondo metodo")
			Log(LastException)
		End Try
	End If
	
	Try
		Dim p As PhoneIntents
		StartActivity(p.OpenBrowser(urli))
	Catch
		Log("Tutti i tentativi di apertira di " & urli & " falliti!")
		Log(LastException)
	End Try
End Sub

Sub ImpostaPreferiti
	animating = True
	
	CLV.AsView.Height = 100%y - DSBottomNavigationView1.Height
	PanelLoadingShow(False, "")
	
	'Imposta la Navigazione
	DSBottomNavigationView1.Menu.Add2(1, 1, "Indietro", xml.GetDrawable("baseline_arrow_back_black_24"))
	DSBottomNavigationView1.Menu.Add2(2, 2, "Mostra", xml.GetDrawable("baseline_remove_red_eye_black_24"))
	DSBottomNavigationView1.Menu.Add2(3, 3, "Condividi", xml.GetDrawable("baseline_share_black_24"))
	
	CLV.AsView.BringToFront
	DSBottomNavigationView1.BringToFront
	AddItem(PanelFav)
	
	'Controlla se il Preferito esiste
	'Controlla se è stato aggiunto nei preferiti
	If File.Exists(File.DirInternal,"favourites") = True Then
		Dim LeggiTxt As TextReader
		Dim strLinea As List
		LeggiTxt.Initialize(File.OpenInput(File.DirInternal,"favourites"))
		strLinea = LeggiTxt.ReadList
		LeggiTxt.Close
		For line = 1 To strLinea.Size
			If strLinea.Get(line - 1) = indirizzo Then
				lblAction2.Text = "Rimuovi Preferito"
				LabelFav.Text = Chr(0xE866)
				If File.Exists(File.DirInternal, Codici.DetermineOfflineTitle(urlw)) = False Then AggiungiOffline
			End If
		Next
	End If
	
	animating = False
End Sub

Sub lblAction2_Click
	Dim b As Label = Sender
	If Not(b.Text = "Rimuovi Preferito") Then
		Codici.Aggiungi_Preferito(indirizzo)
		b.Text = "Rimuovi Preferito"
		LabelFav.Text = Chr(0xE866)
		AggiungiOffline
	Else
		Codici.Rimuovi_Preferito(indirizzo)
		b.Text = "Agg. ai Preferiti"
		LabelFav.Text = Chr(0xE867)
	End If
End Sub

#Region Dialogo
Sub Caricamento(Testo As String)
	Try
		latestdialog = ""
		Try
			ProgressDialogHide
		Catch
			Log("Ignora questo errore, riguarda il Dialog del Caricamento")
		End Try
		
		ProgressDialogShow2(Testo, False)
		latestdialog = Testo
	Catch
		Log(LastException)
	End Try
End Sub

Sub dlgdismiss
	latestdialog = ""
	ProgressDialogHide
End Sub
#End Region

Sub AggiungiOffline
    If Codici.ReadCustomSettings("settings", "nosavefav") = "true" Then Return
	Caricamento("Salvo la Pagina per utilizzo Offline ...")
	
	Wait For(Scarica(urlw, "file", Codici.DetermineOfflineTitle(urlw), 0, False)) Complete (Result As String)
	
	dlgdismiss
	If Result = "" Then ToastMessageShow("Salvataggio pagina Offline fallito", False)
End Sub

Private Sub Scarica(link As String, tipo As String, posizione As String, timeout As Int, cache As Boolean) As ResumableSub
	Dim dd As DownloadDataMio
	dd.link = link
	dd.tipo = tipo
	dd.posizione = posizione
	dd.timeout = timeout
	dd.cache = cache
	dd.attivita = Me
	dd.attivitaname = "Visualizza"
	
	Wait For (CallSub2(Starter, "Scarica", dd)) Complete (Value As String)
	Return Value
End Sub