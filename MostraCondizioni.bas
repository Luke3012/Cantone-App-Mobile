B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Activity
Version=8.5
@EndOfDesignText@
#Region  Activity Attributes 
	#FullScreen: False
	#IncludeTitle: True
#End Region

Sub Process_Globals

End Sub

Sub Globals
	Private Panel1 As Panel
	Private su As StringUtils
	Private Label2 As Label
	Private CustomListView1 As CustomListView
	Private PanelImage As Panel
	Private StylePanel As Panel
	Private Label1 As Label
	Private Accetta As Button
	Private PanelImage2 As Panel
End Sub

Sub Activity_Create(FirstTime As Boolean)
	Activity.LoadLayout("Condizioni")
	Codici.SetStatusBarColor(Colors.White, Activity)
	StylePanel.RemoveView
	
	Dim diff As Int = PanelImage2.Height
	Dim bg As Bitmap = LoadBitmapResize(File.DirAssets, "intestazione_grey_small.png", PanelImage2.Width, PanelImage2.Height, True)
	PanelImage2.SetBackgroundImage(bg).Gravity = Gravity.CENTER
	diff = diff - bg.Height
	PanelImage2.Height = PanelImage2.Height - diff
	PanelImage.Height = PanelImage.Height - diff
	PanelImage.RemoveView
	CustomListView1.Add(PanelImage,"")
	
	Dim diff As Int = su.MeasureMultilineTextHeight(Label2,Label2.Text) - Label2.height
	Label2.Height = su.MeasureMultilineTextHeight(Label2,Label2.Text)
	Panel1.Height = diff + Panel1.Height
	Dim Panelboh As Panel = Label2.Parent
	Panelboh.Height = diff + Panelboh.height
	
	Panel1.RemoveView
	CustomListView1.Add(Panel1,"")
    

End Sub

Sub Activity_Resume
	
End Sub

Sub Activity_Pause (UserClosed As Boolean)

End Sub

Sub ImpostaPredefiniti
	'Imposta il Tempo di Default a 60 Minuti
	Codici.WriteCustomSettings("settings", "checktime", 60)
	
	'Imposta il controllo automatico
	Codici.WriteCustomSettings("settings", "checkcircolari", "true")
	Codici.WriteCustomSettings("settings", "checknotice", "true")
	Codici.WriteCustomSettings("settings", "checkeventi", "true")
	Codici.WriteCustomSettings("settings", "checknotifiche", "true")
	
	'Imposta il tema default
	Codici.WriteCustomSettings("settings", "style", "classic")
	
    'Avvisa che si sta avviando per la primissima volta
	Codici.WriteCustomSettings("settings", "firsttime", "true")
	
	'Imposta il Changelog letto fino all'ultimo
	Codici.WriteCustomSettings("settings", "lchange", Application.VersionCode)
	
	'Scrive i predefiniti nel pannello Azioni Rapide
	Codici.WriteCustomSettings("settings", "actionuno", "impostazioni")
	Codici.WriteCustomSettings("settings", "actiondue", "orario")
	Codici.WriteCustomSettings("settings", "actiontre", "informazioni")
	
	'Autorizza le Condizioni
	Codici.WriteCustomSettings("settings", "autorized", "yes")
End Sub

Sub Accetta_Click
	'Dim Btn As Button = Sender
    
	'If Btn.Text = "Accetta" Then
	'	Btn.Text = "Concludi"
	'	'Pannello Stile
	'	CustomListView1.Clear
	'	Label1.Text = "Scegli il tuo Stile"
	'	Label2.Text = "Scegli lo stile che ritieni più adatto alle tue esigenze."
	'	Dim diff As Int = su.MeasureMultilineTextHeight(Label2,Label2.Text) - Label2.height
	'	Label2.Height = su.MeasureMultilineTextHeight(Label2,Label2.Text)
	'	Panel1.Height = diff + Panel1.Height
	'	Dim Panelboh As Panel = Label2.Parent
	'	Panelboh.Height = diff + Panelboh.height + 10
	'
	'	Panel1.RemoveView
	'	CustomListView1.Add(Panel1,"")
	'	CustomListView1.Add(StylePanel,"")
	'	'CustomListView1.AsView.Height = CustomListView1.AsView.Height + StylePanel.height
		
	'	Return
	'	Else
	'	ImpostaPredefiniti
	'End If
	
	ImpostaPredefiniti
	StartActivity("Main")
	Activity.Finish
End Sub

Sub ClassicStyle_Click
	Codici.WriteCustomSettings("settings", "style", "classic")
    Accetta.Visible = True
End Sub

Sub NewStyle_Click
	Codici.WriteCustomSettings("settings", "style", "modern")
	Accetta.Visible = True
End Sub

Sub Rifiuta_Click
	Activity.Finish
End Sub