package OOPS_Banner_App_UCs;

class CharacterPatternMap {	
	private char character;
	private String[] pattern;
	
	public CharacterPatternMap(char character, String[] pattern) {
		this.character = character;
		this.pattern = pattern;
	}
	
	public char getCharacter() {
		return character;
	}
	
	public String[] getPattern() {
		return pattern;
	}
}

public class UC7_Store_Character_Pattern_In_A_Class {
	
	public static CharacterPatternMap[] createCharacterPatternMaps() {
		CharacterPatternMap[] maps = new CharacterPatternMap[4];
		
		maps[0] = new CharacterPatternMap('O', new String[] {
				"  *****   ",
			    "**     ** ",
				"**     ** ",
				"**     ** ",
				"**     ** ",
				"**     ** ",
				"  *****   ",
		});
		
		maps[1] = new CharacterPatternMap('P', new String[] {
				" ********* ",
			    " **     ** ",
				" **     ** ",
				" ********* ",
				" **        ",
				" **        ",
				" **        ",
		});
		
		maps[2] = new CharacterPatternMap('S', new String[] {
				"    ****** ",
			    "  **       ",
				" **        ",
				"   *****   ",
				"        ** ",
				"       **  ",
				" ******    ",
		});
		
		maps[3] = new CharacterPatternMap(' ', new String[] {
				"           ",
			    "           ",
				"           ",
				"           ",
				"           ",
				"           ",
				"           ",
		});
		
		return maps;
	}
	
	public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
		
		for (CharacterPatternMap map : charMaps) {
			if(map.getCharacter() == ch) {
				return map.getPattern();
			}
		}
		
		return null;
	}
	
	public static void printMessage(String message, CharacterPatternMap[] charMaps) {
		for (int row = 0; row < 7; row++) {
			StringBuilder line = new StringBuilder();
			
			for (char ch : message.toCharArray()) {
				String[] pattern = getCharacterPattern(ch, charMaps);
				
				if(pattern != null) {
					line.append(pattern[row]).append(" ");
				}
			}
			
			System.out.println(line);
		}
	}
	
	public static void main (String[] args) {
		CharacterPatternMap[] charMaps = createCharacterPatternMaps();
		printMessage("OOPS", charMaps);
	}

}
