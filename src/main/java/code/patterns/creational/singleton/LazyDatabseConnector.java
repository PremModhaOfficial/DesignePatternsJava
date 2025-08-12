package code.patterns.creational.singleton;

public class LazyDatabseConnector {
	private static LazyDatabseConnector INSTACE;

	public static LazyDatabseConnector getInstace() {
		if (INSTACE == null) {
			INSTACE = new LazyDatabseConnector();
		}
		return INSTACE;
	}

	private LazyDatabseConnector() {
	}

	public void disconnect() {
		System.out.println("disconnecting to db .... ");
	}

	public void connect() {
		System.out.println("Connecting to db .... ");
	}

}
