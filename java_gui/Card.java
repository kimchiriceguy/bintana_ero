import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JPanel;

class Card extends JPanel {
	public static enum Value {
		ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING
	}

	public static enum Suit {
		SPADES, CLUBS, DIAMONDS, HEARTS
	}

	private Suit _suit;
	private Value _value;
	private Boolean _faceup;
	private Point _location;
	private Point whereAmI;
	private int x;
	private int y;

	private final int x_offset = 10;
	private final int y_offset = 20;
	private final int new_x_offset = x_offset + (CARD_WIDTH - 30);
	final static public int CARD_HEIGHT = 150;
	final static public int CARD_WIDTH = 100;
	final static public int CORNER_ANGLE = 25;

	Card(Suit suit, Value value) {
		_suit = suit;
		_value = value;
		_faceup = false;
		_location = new Point();
		x = 0;
		y = 0;
		_location.x = x;
		_location.y = y;
		whereAmI = new Point();
	}

	Card() {
		_suit = Card.Suit.CLUBS;
		_value = Card.Value.ACE;
		_faceup = false;
		_location = new Point();
		x = 0;
		y = 0;
		_location.x = x;
		_location.y = y;
		whereAmI = new Point();
	}

	public Suit getSuit() {
		switch (_suit) {
			case HEARTS:
				System.out.println("Hearts");
				break;
			case DIAMONDS:
				System.out.println("Diamonds");
				break;
			case SPADES:
				System.out.println("Spades");
				break;
			case CLUBS:
				System.out.println("Clubs");
				break;
		}
		return _suit;
	}

	public Value getValue() {
		switch (_value) {
			case ACE:
				System.out.println(" Ace");
				break;
			case TWO:
				System.out.println(" 2");
				break;
			case THREE:
				System.out.println(" 3");
				break;
			case FOUR:
				System.out.println(" 4");
				break;
			case FIVE:
				System.out.println(" 5");
				break;
			case SIX:
				System.out.println(" 6");
				break;
			case SEVEN:
				System.out.println(" 7");
				break;
			case EIGHT:
				System.out.println(" 8");
				break;
			case NINE:
				System.out.println(" 9");
				break;
			case TEN:
				System.out.println(" 10");
				break;
			case JACK:
				System.out.println(" Jack");
				break;
			case QUEEN:
				System.out.println(" Queen");
				break;
			case KING:
				System.out.println(" King");
				break;
		}
		return _value;
	}

	public void setWhereAmI(Point p) {
		whereAmI = p;
	}

	public Point getWhereAmI() {
		return whereAmI;
	}

	public Point getXY() {
		return new Point(x, y);
	}

	public Boolean getFaceStatus() {
		return _faceup;
	}

	public void setXY(Point p) {
		x = p.x;
		y = p.y;

	}

	public void setSuit(Suit suit) {
		_suit = suit;
	}

	public void setValue(Value value) {
		_value = value;
	}

	public Card setFaceup() {
		_faceup = true;
		return this;
	}

	public Card setFacedown() {
		_faceup = false;
		return this;
	}

	@Override
	public boolean contains(Point p) {
		Rectangle rect = new Rectangle(whereAmI.x, whereAmI.y, Card.CARD_WIDTH, Card.CARD_HEIGHT);
		return (rect.contains(p));
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		// Text-based card drawing so stacked cards remain visible
		RoundRectangle2D rect = new RoundRectangle2D.Double(
				_location.x,
				_location.y,
				CARD_WIDTH,
				CARD_HEIGHT,
				CORNER_ANGLE,
				CORNER_ANGLE
		);

		if (_faceup) {
			g2d.setColor(Color.WHITE);
		} else {
			// back of card
			g2d.setColor(new Color(0x00, 0x40, 0x80));
		}
		g2d.fill(rect);
		g2d.setColor(Color.BLACK);
		g2d.draw(rect);

		if (_faceup) {
			String rankText = "";
			switch (_value) {
				case ACE:   rankText = "A"; break;
				case TWO:   rankText = "2"; break;
				case THREE: rankText = "3"; break;
				case FOUR:  rankText = "4"; break;
				case FIVE:  rankText = "5"; break;
				case SIX:   rankText = "6"; break;
				case SEVEN: rankText = "7"; break;
				case EIGHT: rankText = "8"; break;
				case NINE:  rankText = "9"; break;
				case TEN:   rankText = "10"; break;
				case JACK:  rankText = "J"; break;
				case QUEEN: rankText = "Q"; break;
				case KING:  rankText = "K"; break;
			}

			String suitText = "";
			boolean isRed = false;
			switch (_suit) {
				case HEARTS:
					suitText = "\u2665"; // ♥
					isRed = true;
					break;
				case DIAMONDS:
					suitText = "\u2666"; // ♦
					isRed = true;
					break;
				case CLUBS:
					suitText = "\u2663"; // ♣
					break;
				case SPADES:
					suitText = "\u2660"; // ♠
					break;
			}

			g2d.setColor(isRed ? Color.RED : Color.BLACK);
			g2d.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
			g2d.drawString(rankText + suitText, _location.x + x_offset, _location.y + y_offset);
		}
	}

}// END Card