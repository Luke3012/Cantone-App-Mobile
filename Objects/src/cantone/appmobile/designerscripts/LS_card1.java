package cantone.appmobile.designerscripts;
import anywheresoftware.b4a.objects.TextViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.BA;


public class LS_card1{

public static void LS_general(java.util.LinkedHashMap<String, anywheresoftware.b4a.keywords.LayoutBuilder.ViewWrapperAndAnchor> views, int width, int height, float scale) {
anywheresoftware.b4a.keywords.LayoutBuilder.setScaleRate(0.3);
if ((anywheresoftware.b4a.keywords.LayoutBuilder.getScreenSize()<4.5d)) { 
;
((anywheresoftware.b4a.keywords.LayoutBuilder.DesignerTextSizeMethod)views.get("lbltitle").vw).setTextSize((float)(18d));
;};
views.get("lbldescrizionemore").vw.setTop((int)((views.get("lbldescrizione").vw.getTop() + views.get("lbldescrizione").vw.getHeight()) - (views.get("lbldescrizionemore").vw.getHeight())));

}
}