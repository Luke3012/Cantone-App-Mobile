package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_scegli{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("panel1").vw.setHeight((int)((50d / 100 * height)));
views.get("panel2").vw.setHeight((int)((50d / 100 * height)));
views.get("panel3").vw.setTop((int)((views.get("panel1").vw.getTop() + views.get("panel1").vw.getHeight())));
views.get("panel4").vw.setTop((int)((views.get("panel2").vw.getTop() + views.get("panel2").vw.getHeight())));
views.get("panel3").vw.setHeight((int)((50d / 100 * height)));
views.get("panel4").vw.setHeight((int)((50d / 100 * height)));
views.get("panel1").vw.setWidth((int)((50d / 100 * width)));
views.get("oraributton").vw.setWidth((int)((views.get("panel1").vw.getWidth())-((views.get("oraributton").vw.getLeft())*2d)));
views.get("oraributton").vw.setHeight((int)((views.get("panel1").vw.getHeight())-((views.get("oraributton").vw.getTop())*2d)-(views.get("orarilabel").vw.getHeight())));
views.get("orarilabel").vw.setTop((int)((views.get("oraributton").vw.getTop() + views.get("oraributton").vw.getHeight())));
views.get("orarilabel").vw.setWidth((int)((views.get("oraributton").vw.getWidth())));
views.get("panel2").vw.setWidth((int)((50d / 100 * width)));
//BA.debugLineNum = 17;BA.debugLine="SettingButton.Width = OrariButton.Width"[Scegli/General script]
views.get("settingbutton").vw.setWidth((int)((views.get("oraributton").vw.getWidth())));
//BA.debugLineNum = 18;BA.debugLine="SettingButton.Height = OrariButton.Height"[Scegli/General script]
views.get("settingbutton").vw.setHeight((int)((views.get("oraributton").vw.getHeight())));
//BA.debugLineNum = 19;BA.debugLine="SettingLabel.Top = OrariButton.Bottom"[Scegli/General script]
views.get("settinglabel").vw.setTop((int)((views.get("oraributton").vw.getTop() + views.get("oraributton").vw.getHeight())));
//BA.debugLineNum = 20;BA.debugLine="SettingLabel.Width = OrariLabel.Width"[Scegli/General script]
views.get("settinglabel").vw.setWidth((int)((views.get("orarilabel").vw.getWidth())));
//BA.debugLineNum = 21;BA.debugLine="Panel2.Left = Panel1.Right"[Scegli/General script]
views.get("panel2").vw.setLeft((int)((views.get("panel1").vw.getLeft() + views.get("panel1").vw.getWidth())));
//BA.debugLineNum = 23;BA.debugLine="Panel3.Width = 50%x"[Scegli/General script]
views.get("panel3").vw.setWidth((int)((50d / 100 * width)));
//BA.debugLineNum = 24;BA.debugLine="InformazioniButton.Width = OrariButton.Width"[Scegli/General script]
views.get("informazionibutton").vw.setWidth((int)((views.get("oraributton").vw.getWidth())));
//BA.debugLineNum = 25;BA.debugLine="InformazioniButton.Height = OrariButton.Height"[Scegli/General script]
views.get("informazionibutton").vw.setHeight((int)((views.get("oraributton").vw.getHeight())));
//BA.debugLineNum = 26;BA.debugLine="InformazioniLabel.Top = OrariButton.Bottom"[Scegli/General script]
views.get("informazionilabel").vw.setTop((int)((views.get("oraributton").vw.getTop() + views.get("oraributton").vw.getHeight())));
//BA.debugLineNum = 27;BA.debugLine="InformazioniLabel.Width = OrariLabel.Width"[Scegli/General script]
views.get("informazionilabel").vw.setWidth((int)((views.get("orarilabel").vw.getWidth())));
//BA.debugLineNum = 28;BA.debugLine="Panel4.Left = Panel3.Right"[Scegli/General script]
views.get("panel4").vw.setLeft((int)((views.get("panel3").vw.getLeft() + views.get("panel3").vw.getWidth())));
//BA.debugLineNum = 30;BA.debugLine="Panel4.Width = 50%x"[Scegli/General script]
views.get("panel4").vw.setWidth((int)((50d / 100 * width)));
//BA.debugLineNum = 31;BA.debugLine="ProssButton.Width = OrariButton.Width"[Scegli/General script]
views.get("prossbutton").vw.setWidth((int)((views.get("oraributton").vw.getWidth())));
//BA.debugLineNum = 32;BA.debugLine="ProssButton.Height = OrariButton.Height"[Scegli/General script]
views.get("prossbutton").vw.setHeight((int)((views.get("oraributton").vw.getHeight())));
//BA.debugLineNum = 33;BA.debugLine="ProssLabel.Top = OrariButton.Bottom"[Scegli/General script]
views.get("prosslabel").vw.setTop((int)((views.get("oraributton").vw.getTop() + views.get("oraributton").vw.getHeight())));
//BA.debugLineNum = 34;BA.debugLine="ProssLabel.Width = OrariLabel.Width"[Scegli/General script]
views.get("prosslabel").vw.setWidth((int)((views.get("orarilabel").vw.getWidth())));

}
}