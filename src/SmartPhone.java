
public class SmartPhone {

	public static void main(String[] args) {
		
		try {
			MusicPlayer.setVolume(130);
		} catch (IllegalArgumentException e) {
			System.out.println("音量が不正です。音量は変更されません。");
		}
		MusicPlayer.showVolume();
	}

}
