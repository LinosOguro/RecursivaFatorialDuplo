package controller;

public class FatorialDuploController {

	public FatorialDuploController() {
		super();
	}
	
	public int fatorial(int n) {
		if (n == 1) {
			return 1;
		} else {
			return n * fatorial(n - 2);
		}
	}
}
