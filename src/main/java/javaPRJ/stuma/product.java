package javaPRJ.stuma;

public class product {

	private long proID;
	private String proName;
	private double proPrice;
	private double proRate;
	private double proQty;

	public product(long proID, String proName, double proPrice, double proRate, double proQty) {
		super();
		this.proID = proID;
		this.proName = proName;
		this.proPrice = proPrice;
		this.proRate = proRate;
		this.proQty = proQty;
	}

	@Override
	public String toString() {
		return "product [proID=" + proID + ", proName=" + proName + ", proPrice=" + proPrice + ", proRate=" + proRate
				+ ", proQty=" + proQty + "]";
	}
	
}
