package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_actionsedit{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
//BA.debugLineNum = 2;BA.debugLine="AutoScaleAll"[ActionsEdit/General script]
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
//BA.debugLineNum = 3;BA.debugLine="unoEdit.Width = (PanelEditActions.Width / 3) - (unoEdit.Left * 1.2)"[ActionsEdit/General script]
views.get("unoedit").vw.setWidth((int)(((views.get("paneleditactions").vw.getWidth())/3d)-((views.get("unoedit").vw.getLeft())*1.2d)));
//BA.debugLineNum = 4;BA.debugLine="dueEdit.Width = unoEdit.Width"[ActionsEdit/General script]
views.get("dueedit").vw.setWidth((int)((views.get("unoedit").vw.getWidth())));
//BA.debugLineNum = 5;BA.debugLine="treEdit.Width = unoEdit.Width"[ActionsEdit/General script]
views.get("treedit").vw.setWidth((int)((views.get("unoedit").vw.getWidth())));
//BA.debugLineNum = 6;BA.debugLine="dueEdit.HorizontalCenter = PanelEditActions.Width / 2"[ActionsEdit/General script]
views.get("dueedit").vw.setLeft((int)((views.get("paneleditactions").vw.getWidth())/2d - (views.get("dueedit").vw.getWidth() / 2)));
//BA.debugLineNum = 7;BA.debugLine="treEdit.Left = dueEdit.Right + unoEdit.Left"[ActionsEdit/General script]
views.get("treedit").vw.setLeft((int)((views.get("dueedit").vw.getLeft() + views.get("dueedit").vw.getWidth())+(views.get("unoedit").vw.getLeft())));
//BA.debugLineNum = 8;BA.debugLine="unoEdit.Right = dueEdit.Left - unoEdit.Left"[ActionsEdit/General script]
views.get("unoedit").vw.setLeft((int)((views.get("dueedit").vw.getLeft())-(views.get("unoedit").vw.getLeft()) - (views.get("unoedit").vw.getWidth())));
//BA.debugLineNum = 10;BA.debugLine="unoEdit2.Width = unoEdit.Width"[ActionsEdit/General script]
views.get("unoedit2").vw.setWidth((int)((views.get("unoedit").vw.getWidth())));
//BA.debugLineNum = 11;BA.debugLine="dueEdit2.Width = dueEdit.Width"[ActionsEdit/General script]
views.get("dueedit2").vw.setWidth((int)((views.get("dueedit").vw.getWidth())));
//BA.debugLineNum = 12;BA.debugLine="treEdit2.Width = treEdit.Width"[ActionsEdit/General script]
views.get("treedit2").vw.setWidth((int)((views.get("treedit").vw.getWidth())));
//BA.debugLineNum = 13;BA.debugLine="unoEdit3.Width = unoEdit2.Width"[ActionsEdit/General script]
views.get("unoedit3").vw.setWidth((int)((views.get("unoedit2").vw.getWidth())));
//BA.debugLineNum = 14;BA.debugLine="dueEdit3.Width = dueEdit2.Width"[ActionsEdit/General script]
views.get("dueedit3").vw.setWidth((int)((views.get("dueedit2").vw.getWidth())));
//BA.debugLineNum = 15;BA.debugLine="treEdit3.Width = treEdit2.Width"[ActionsEdit/General script]
views.get("treedit3").vw.setWidth((int)((views.get("treedit2").vw.getWidth())));

}
}