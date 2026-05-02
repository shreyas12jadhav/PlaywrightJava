package utils;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class Screenshotutil {
	
	public static String takeScreenshot(Page page, String testName) {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmSS")
				.format(new Date());
		
		String path = "test-output/screenshot/"+testName+"_"+timestamp
				+".png";
		
		page.screenshot(new Page.ScreenshotOptions()
				.setPath(Paths.get(path)).setFullPage(false));
		
		return path;
								
	}

}
