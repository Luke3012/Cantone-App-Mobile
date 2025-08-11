package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_cardfav{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("lbldescrizionefav").vw.setTop((int)((views.get("lblaction1fav").vw.getTop())-5d - (views.get("lbldescrizionefav").vw.getHeight())));
views.get("lbldescrizionemorefav").vw.setTop((int)((views.get("lbldescrizionefav").vw.getTop() + views.get("lbldescrizionefav").vw.getHeight()) - (views.get("lbldescrizionemorefav").vw.getHeight())));
views.get("lblnumfav").vw.setTop((int)((views.get("lbltitlefav").vw.getTop())));
views.get("lblnumfav").vw.setHeight((int)((views.get("lbldatefav").vw.getTop() + views.get("lbldatefav").vw.getHeight())-(views.get("lblnumfav").vw.getTop())));

}
}