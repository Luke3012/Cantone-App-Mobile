package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_cardevento2{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
anywheresoftware.b4a.keywords.LayoutBuilder.scaleAll(views);
views.get("titoloevento").vw.setLeft((int)(((views.get("panelevento").vw.getWidth())/2d)-((views.get("titoloevento").vw.getWidth())/2d)));
views.get("descrizioneevento").vw.setLeft((int)(((views.get("panelevento").vw.getWidth())/2d)-((views.get("descrizioneevento").vw.getWidth())/2d)));

}
}