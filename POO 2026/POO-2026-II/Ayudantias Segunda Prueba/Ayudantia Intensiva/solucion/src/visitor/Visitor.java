package visitor;

import dominio.CineA;
import dominio.CineB;
import dominio.CineC;
import dominio.CineD;

public interface Visitor {

    int visitar(CineA cine);

    int visitar(CineB cine);

    int visitar(CineC cine);

    int visitar(CineD cine);
}
