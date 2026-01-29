package OOPS_Banner_App_UCs;

public class UC6_Refactor_Banner_Logic_Into_Functions {
	
	public static String[] getOPattern() {
		return new String[] {
				"  *****   ",
			    "**     ** ",
				"**     ** ",
				"**     ** ",
				"**     ** ",
				"**     ** ",
				"  *****   ",
		};
	}
	
	public static String[] getO2Pattern() {
		return new String[] {
				"  *****   ",
			    "**     ** ",
				"**     ** ",
				"**     ** ",
				"**     ** ",
				"**     ** ",
				"  *****   ",
		};
	}
	
	public static String[] getPPattern() {
		return new String[] {
				" ********* ",
			    " **     ** ",
				" **     ** ",
				" ********* ",
				" **        ",
				" **        ",
				" **        ",
		};
	}
	
	public static String[] getSPattern() {
		return new String[] {
				"    ****** ",
			    "  **       ",
				" **        ",
				"   *****   ",
				"        ** ",
				"       **  ",
				" ******    ",
		};
	}

	
	public static void main (String[] args) {	
		String[] opattern = getOPattern();
		String[] o2pattern = getO2Pattern();
		String[] ppattern = getPPattern();
		String[] spattern = getSPattern();
		
		for (int i = 0; i < opattern.length; i++) {
			System.out.println(opattern[i] + o2pattern[i] + ppattern[i] + spattern[i]);
		}
	}

}
