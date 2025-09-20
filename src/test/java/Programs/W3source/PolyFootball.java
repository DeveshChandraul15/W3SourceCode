package Programs.W3source;

public class PolyFootball extends PolymorphismSports{
	@Override
	public void play() {
		System.out.println(" Football Playing ");
		
	}
	@Override
	public void numOfPlayers() {
		System.out.println("Ten players");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PolymorphismSports ps= new PolymorphismSports();
		ps.play();
		ps.numOfPlayers();
	}

}
