package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_cardavviso{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("progressbaravviso2").vw.setTop((int)(((views.get("panelavvisoload").vw.getHeight())/2d)-((views.get("progressbaravviso2").vw.getHeight())/2d)));
views.get("lblavvisoload").vw.setTop((int)(((views.get("panelavvisoload").vw.getHeight())/2d)-((views.get("lblavvisoload").vw.getHeight())/2d)));
views.get("lblavvisoload").vw.setLeft((int)((views.get("panelavvisoload").vw.getWidth())-(views.get("progressbaravviso2").vw.getLeft()) - (views.get("lblavvisoload").vw.getWidth())));
views.get("lblavvisoload").vw.setLeft((int)((views.get("progressbaravviso2").vw.getLeft() + views.get("progressbaravviso2").vw.getWidth())+15d));

}
}