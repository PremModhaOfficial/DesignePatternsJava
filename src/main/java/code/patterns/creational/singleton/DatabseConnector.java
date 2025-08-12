package code.patterns.creational.singleton;

public class DatabseConnector {
	// EGER
	private final static DatabseConnector INSTACE = new DatabseConnector();

	public static DatabseConnector getInstace() {
		return INSTACE;
	}

	private DatabseConnector() {
	}

	public void disconnect() {
		System.out.println("disconnecting to db .... ");
	}

	public void connect() {
		System.out.println("Connecting to db .... ");
	}

}
