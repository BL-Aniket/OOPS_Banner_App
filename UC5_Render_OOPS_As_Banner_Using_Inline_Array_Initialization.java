package OOPS_Banner_App_UCs;

public class UC5_Render_OOPS_As_Banner_Using_Inline_Array_Initialization {

	public static void main(String[] args) {
		String[] oops = {
				String.join(" ", "  *****   ", "   *****   ", " ********* ", "    ****** "),
			    String.join(" ", "**     ** ", " **     ** ", " **     ** ", "  **       "),
				String.join(" ", "**     ** ", " **     ** ", " **     ** ", " **        "),
				String.join(" ", "**     ** ", " **     ** ", " ********* ", "   *****   "),
				String.join(" ", "**     ** ", " **     ** ", " **        ", "        ** "),
				String.join(" ", "**     ** ", " **     ** ", " **        ", "       **  "),
				String.join(" ", "  *****   ", "   *****   ", " **        ", " ******    "),
		};
		
		for (String line : oops) {
			System.out.println(line);
		}

	}

}
