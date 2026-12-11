package tp.j15_16_17;

public class Dto {
	
	public record Address(Integer number,String street,String zipCode,String town) {
	};
	
	public record Person(Integer id,String firstName,String lastName,Address address) {
		public Person(Integer id,String firstName,String lastName) {
			this(id,firstName,lastName,null);
		}
	};
	
	//... record LineRecord(...) en PHASE3 du Tp de Synthese
	/*
	public record RectangleRecord(int x1,int y1,int largeur,int hauteur,String fillColor) {

	}
	*/

	public record RectangleRecord(int x1,int y1,int largeur,int hauteur,String fillColor) {
		@Override
		public String toString() {
			return """
					{
					  "x1" : %d,
					  "y1" : %d,
					  "largeur" : %d,
					  "hauteur" : %d,
					  "fillColor" : "%s"
					}
					""".formatted(x1,y1,largeur,hauteur,fillColor);
		}
	};


	
	//... record CircleRecord(...) en PHASE3 du Tp de Synthese
	public record CircleRecord(int xc,int yc,int radius,String fillColor) {
		@Override
		public String toString() {
			return """
					{
					  "xc" : %d,
					  "yc" : %d,
					  "radius" : %d,
					  "fillColor" : "%s"
					}
					""".formatted(xc,yc,radius,fillColor);
		}
	};
	
	//... record FigureRecord(...) en PHASE3 du Tp de Synthese

	
	//En PHASE4 du Tp de synthese , redéfinir la méthode .toString() de chaque
	// ...Record de maniére à générer une chaine de caractère au format JSON
	//en s'appuyant sur un TextBloc multiline (encadré par """ et """)
	//et en utilisant .formatted(...,...,...,...);
}
