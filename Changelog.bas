B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=8.5
@EndOfDesignText@
Sub Process_Globals
	
End Sub

Public Sub GetChanges(Version As Int) As String
	Try
	    Dim Testo As String
		Dim count As Int = 0
		Do While Version < Application.VersionCode
			Version = Version + 1
			Dim hei As String = Testi(Application.VersionCode - count)
			count = count + 1
			If hei <> "" Then Testo = Testo & hei & CRLF
		Loop
	    
		Return Testo.Trim
	Catch
		Log(LastException)
		Log("Errore durante l'ottenimento delle informazioni per il Changelog")
		
		Return ""
	End Try
End Sub

Sub Testi(Cur As Int) As String
	'Inizializza Lista
	Dim Testo As List
	If Testo.IsInitialized = False Then Testo.Initialize
	
	Testo.Add("Versione " & Codici.DecodeVersion(Cur))
	'Legge le Versioni
	Select Cur
		Case 250
			Testo.Add(" * Release Stabile")
		Case 252
			Testo.Add(" * Risolto problema di apertura di alcune circolari")
			Testo.Add(" * Aggiunto supporto per Tablet")
		Case 254
			Testo.Add(" * Migliorate le Prestazioni: adesso l'App impiega un terzo del tempo per caricare un articolo e l'orario scolastico")
			Testo.Add(" * Migliorato il Layout : in alcune occasioni visualizzerai i contenuti con una maggior coerenza nella grafica, sono state eliminate quelle piccole imperfezioni che rendevano l'esperienza meno piacevole")
			Testo.Add(" * Adesso puoi ruotare lo smartphone quando utilizzi CantoneAPP")
			Testo.Add(" * Risolti alcuni errori importanti")
		Case 258
			Testo.Add(" + Adesso puoi personalizzare le Azioni Rapide (clicca sull'icona a forma di matita)")
			Testo.Add(" + Puoi adesso decidere (nelle Impostazioni) che pagina visualizzare all'avvio di Cantone APP: puoi scegliere tra Pagina Home, Notizie o Orario Scolastico")
			Testo.Add(" * Alcune migliorie")
			Testo.Add(" * Risolti alcuni bug")
		Case 259
			Testo.Add(" * Piccole migliorie")
		Case 261
			Testo.Add(" * Caricamenti ancora più veloci")
			Testo.Add(" + Migliorie nel Pannello Eventi della Pagine Home: sono mostrate adesso più informazioni")
			Testo.Add(" * E altro che non ricordo..")
		Case 262
			Testo.Add(" * Sono stati risolti alcuni errori che non permettevano la visualizzazione del Pannello 'Ultimo Avviso' nella Pagina Home")
			Testo.Add(" * Altre ottimizzazioni e miglioramenti")
		Case 264
			Testo.Add(" + E' stato aggiunto un piccolo paragrafo che mostra un'anteprima del contenuto dell'articolo")
			Testo.Add(" + Sono state aggiunte le notifiche per la sezione Eventi")
			Testo.Add(" * E' stata migliorata la gestione delle opzioni delle Notifiche: adesso puoi disattivarle con un tocco!")
			Testo.Add(" * Migliorato il layout degli elementi")
		Case 265
			Testo.Add(" * Migliorata l'interfaccia: adesso le animazioni risulteranno più fluide e piacevoli")
			Testo.Add(" * La funzione Orario Scolastico è stata migliorata")
			Testo.Add(" * E' stato risolto un problema con la lettura Offline degli Eventi")
			Testo.Add(" * Altre correzioni e migliorie")
		Case 266
			Testo.Add(" * Migliorata ancora una volta la funzione Orario Scolastico")
			Testo.Add(" * Miglioramenti nello scorrimento delle Pagine")
			Testo.Add(" * Risoluzione di problemi minori")
		Case 267
			Testo.Add(" * Piccole migliorie nella gestione delle notifiche")
			Testo.Add(" * Altre ottimizzazioni e miglioramenti")
		Case 268
			Testo.Add(" * La visualizzazione degli articoli è stata migliorata")
			Testo.Add(" * Risolti alcuni problemi che facevano chiudere inaspettatamente l'App")
			Testo.Add(" * Altre migliorie e ottimizzazioni")
		Case 269
			Testo.Add(" * Migliorata l'interfaccia")
			Testo.Add(" * Migliorata la funzione ""Avvisi""")
		Case 280
			Testo.Add(" + Adesso per aprire un articolo non devi più attendere il caricamento degli Eventi!")
			Testo.Add(" + Puoi adesso scorrere tra le varie schede degli Eventi con uno Swipe")
			Testo.Add(" + Adesso Cantone App supporta pienamente il Multi-Window!")
			Testo.Add(" * Migliorie nel design degli elementi")
			Testo.Add(" * Risolti alcuni problemi che impedivano il corretto funzionamento dell'App, soprattutto quando il collegamento dati (3G/4G) risultava instabile")
			Testo.Add(" - Rimosse alcune autorizzazioni inutili (Accesso a lettura e scrittura su memoria esterna)")
			Testo.Add(" + Auguro a tutti buone vacanze estive! Grazie per aver Scaricato CantoneApp, eventuali aggiornamenti di aggiunta di nuove funzionalità e correzioni di problemi riprenderanno a partire dal nuovo anno scolastico!")
		Case 287
			Testo.Add(" * Miglioramenti nella gestione delle notifiche")
			Testo.Add(" * Buone Vacanze!" & CRLF & " - Luca")
		Case 290
			Testo.Add(" + Aggiornato l'Orario Scolastico all'A.S. 2019/2020 (purtroppo i tecnici della scuola si sono dimenticati di aggiornare il file del server.. quindi ho provveduto io)")
			Testo.Add(" * Visualizzazione degli Articoli migliorata")
			Testo.Add(" * Piccole migliorie nell'interfaccia")
			Testo.Add(" * Risolti alcuni problemi (alcune Circolari non si aprivano)")
		Case 292
			Testo.Add(" + Adesso puoi vedere e ingrandire le immagini degli avvisi! (Basta che ci clicchi sopra)")
			Testo.Add(" * Ottimizzazioni interne per migliorare leggermente l'esperienza")
			Testo.Add(" * Sono stati risolti alcuni problemi segnalati")
		Case 296
			Testo.Add(" * Risolto un errore in cui le ultime notizie non venivano caricate correttamente")
	End Select
	
	'Conclude, trasforma la lista in stringa
	Dim Test As String = ""
	If Testo.Size > 1 Then
		For i = 0 To Testo.Size - 1
			Test = Test & Testo.Get(i) & CRLF
		Next
	End If
	Testo.Clear
	Return Test
End Sub

