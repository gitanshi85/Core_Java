package package1;

public class office {


			//public :- it is globally accessible
		public void hr() {
			System.out.println("Hr deprt");
		}

		//default:- in the same package
		void engineering() {
			System.out.println("Engineers space");
		}

		//private:- within the same class
		private void it() {
			System.out.println("IT depart");
		}

		//protected:-within the same package , outside package with inheritance
		protected void admin() {
			System.out.println("Admin");
		}

		public static void main(String[] args) {
			office of = new office();

			of.hr();
			of.it();
			of.admin();
			of.engineering();
		}

	}

