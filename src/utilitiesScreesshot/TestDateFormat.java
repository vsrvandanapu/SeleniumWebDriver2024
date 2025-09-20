package utilitiesScreesshot;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestDateFormat {

	public static void main(String[] args) {
		
		Date d = new Date();
		System.out.println(d);
		DateFormat df = new SimpleDateFormat("YYYY_MM_dd_HH_mm_ss");
		String date = df.format(d);
		System.out.println(date);

	}

}
