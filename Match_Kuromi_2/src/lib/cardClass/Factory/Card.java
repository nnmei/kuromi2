package lib.cardClass.Factory;

import javax.swing.Icon;
import javax.swing.ImageIcon;

public interface Card {
    Icon cardImageIcon = null;
    String getName();
    ImageIcon getImage();
    int getScore();
    String getDescription();
}