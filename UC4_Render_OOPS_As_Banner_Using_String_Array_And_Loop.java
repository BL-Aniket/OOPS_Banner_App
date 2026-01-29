package OOPS_Banner_App_UCs;

public class UC4_Render_OOPS_As_Banner_Using_String_Array_And_Loop {

	public static void main(String[] args) {
		String[] oops;
		
		oops = new String[7];
		
		oops[0] = String.join(" ", "  *****   ", "   *****   ", " ********* ", "    ****** ");
	    oops[1] = String.join(" ", "**     ** ", " **     ** ", " **     ** ", "  **       ");
		oops[2] = String.join(" ", "**     ** ", " **     ** ", " **     ** ", " **        ");
		oops[3] = String.join(" ", "**     ** ", " **     ** ", " ********* ", "   *****   ");
		oops[4] = String.join(" ", "**     ** ", " **     ** ", " **        ", "        ** ");
		oops[5] = String.join(" ", "**     ** ", " **     ** ", " **        ", "       **  ");
		oops[6] = String.join(" ", "  *****   ", "   *****   ", " **        ", " ******    ");
		
		int i;
		
		for (i = 0; i < oops.length; i++) {
			System.out.println(oops[i]);
		}
	}

}
