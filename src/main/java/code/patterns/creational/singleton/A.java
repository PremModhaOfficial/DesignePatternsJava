
package code.patterns.creational.singleton;

public class A {
	public static void main(String[] args) {

		// compile error
		// new DatabseConnector();

		// use istead
		DatabseConnector db = DatabseConnector.getInstace();
		db.connect();
		db.disconnect();

		if (db == DatabseConnector.getInstace()) {
			System.out.println("db==databaseConnector.getInstace() -> " + db == DatabseConnector.getInstace());
		}

	}
}
