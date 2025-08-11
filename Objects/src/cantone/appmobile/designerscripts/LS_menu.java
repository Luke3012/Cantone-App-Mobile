package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_menu{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("unobutton").vw.setWidth((int)((views.get("actionspanel").vw.getWidth())/3d));
views.get("duebutton").vw.setWidth((int)((views.get("unobutton").vw.getWidth())));
views.get("trebutton").vw.setWidth((int)((views.get("unobutton").vw.getWidth())));
views.get("duebutton").vw.setLeft((int)((views.get("unobutton").vw.getLeft() + views.get("unobutton").vw.getWidth())));
views.get("trebutton").vw.setLeft((int)((views.get("duebutton").vw.getLeft() + views.get("duebutton").vw.getWidth())));
views.get("unolabel").vw.setWidth((int)((views.get("unobutton").vw.getWidth())));
views.get("duelabel").vw.setWidth((int)((views.get("duebutton").vw.getWidth())));
views.get("trelabel").vw.setWidth((int)((views.get("trebutton").vw.getWidth())));
views.get("duelabel").vw.setLeft((int)((views.get("duebutton").vw.getLeft())));
views.get("trelabel").vw.setLeft((int)((views.get("trebutton").vw.getLeft())));
views.get("usertext").vw.setLeft((int)((views.get("usercontrol").vw.getLeft() + views.get("usercontrol").vw.getWidth())+(views.get("usercontrol").vw.getLeft())));
//BA.debugLineNum = 19;BA.debugLine="UserText.Width = UserPanel.Width - (UserControl.Left * 3) - UserControl.Width"[Menu/General script]
views.get("usertext").vw.setWidth((int)((views.get("userpanel").vw.getWidth())-((views.get("usercontrol").vw.getLeft())*3d)-(views.get("usercontrol").vw.getWidth())));
//BA.debugLineNum = 22;BA.debugLine="LoadEventProgress.Left = (PanelRecentEvents2.Width / 2) - (LoadEventProgress.Width / 2)"[Menu/General script]
views.get("loadeventprogress").vw.setLeft((int)(((views.get("panelrecentevents2").vw.getWidth())/2d)-((views.get("loadeventprogress").vw.getWidth())/2d)));

}
}