import java.util.Scanner;

class Document
{
    protected String titre;
    protected int id;
    protected int np;

    public Document (String titre , int id , int np)
    {
        this.titre=titre;
        this.id=id;
        this.np=np;
    }

    @Override
    public String toString ()
    { return "ce document : "+titre+" / "+id+" / "+np ;}
}

class Periodique extends Document
{
    private int parution;
    
    public Periodique (String titre , int id , int np , int parution) 
    {
        super(titre,id,np);
        this.parution=parution;
    }

    @Override
    public String toString ()
    { return "cette periodique : "+titre+" / "+id+" / "+np+" / "+parution ;}

    public int getparution()
    { return parution; }

    public void setparution(int parution)
    { this.parution = parution ;}
}

class Article extends Document
{
    protected String auteur;

    public Article (String titre , int id , int np , String auteur)
    {
        super(titre,id,np);
        this.auteur=auteur;
    }

    @Override
    public String toString ()
    { return "cette article : "+titre+" / "+id+" / "+np+" / "+auteur ;}

}

class Livre extends Article
{
    private String editeur;

    public Livre (String titre , int id , int np , String auteur , String editeur)
    {
        super(titre,id,np,auteur);
        this.editeur=editeur;
    }

    @Override
    public String toString ()
    { return "ce livre : "+titre+" / "+id+" / "+np+" / "+editeur ;}

    public String getediteur()
    { return editeur; }

    public void setediteur(String editeur)
    { this.editeur = editeur ;}
}

class Biblio
{
    private Document[] listdoc;
    private int nbdoc;
    private int max;

    public Biblio (int max)
    { 
        this.max=max; 
        this.listdoc = new Document[max];
    }

    public int getcapacite()
    { return max; }

    public int getnumber()
    { return nbdoc; }


    public void ajouterdoc(Document d)
    {
        if (nbdoc>=max) 
        { 
            System.out.println("la liste est pleine!!!!!!!!!!!!!!!!!!!!!!!!!");
            return ;
        }
        
        if (nbdoc == 0) 
        {
            listdoc[0] = d;
            nbdoc++;                 
            return; 
        }
        
        int i=0;
        while (i<nbdoc && listdoc[i].id < d.id)
        {
            i++;
        }
        for (int j=nbdoc ; j>i ; j--)
        {
            listdoc[j]=listdoc[j-1];
        }

        listdoc[i]=d;
        nbdoc++;
    }

    public void supprimer(int num)
    {
        int i=0;
        while (i<nbdoc && listdoc[i].id != num)
        {
            i++;
        }
        for (int j=i ; j<nbdoc ; j++)
        {
            listdoc[j]=listdoc[j+1];
        }
        nbdoc--;
    }

    public void inventaire()
    {
        for (int i=0 ; i<nbdoc ; i++)
        {
            System.out.println(listdoc[i].toString());
        }
    }

    public Biblio listlivre()
    {
        Biblio blivre = new Biblio(max);
        for (int i=0 ; i<nbdoc ; i++)
        {
            if (listdoc[i] instanceof Livre)
            {
                blivre.ajouterdoc(listdoc[i]);
            }
        }
        return blivre;
    }

    public Biblio listarticle()
    {
        Biblio bart = new Biblio(max);
        for (int i=0 ; i<nbdoc ; i++)
        {
            if (listdoc[i] instanceof Article)
            {
                bart.ajouterdoc(listdoc[i]);
            }
        }
        return bart;
    }

    public Biblio listdoc()
    {
        Biblio bdoc = new Biblio(max);
        for (int i=0 ; i<nbdoc ; i++)
        {
            if (listdoc[i] instanceof Document)
            {
                bdoc.ajouterdoc(listdoc[i]);
            }
        }
        return bdoc;
    }

    public Biblio listperiod()
    {
        Biblio bperiod = new Biblio(max);
        for (int i=0 ; i<nbdoc ; i++)
        {
            if (listdoc[i] instanceof Periodique)
            {
                bperiod.ajouterdoc(listdoc[i]);
            }
        }
        return bperiod;
    }
}

public class TestBilblio 
{
    public static void main(String [] args)
    {
        Document d = new Document("java", 0, 2);
        Livre l = new Livre("The brother's karamazov", 2020, 265, "fyedo.D", "anonym");
        Article a = new Article("Marine energy", 143, 28, "Henry Loss");
        Periodique p = new Periodique("Ikigai", 256, 580, 11);

        Biblio maktba = new Biblio(10);

        maktba.ajouterdoc(d);
        maktba.ajouterdoc(l);
        maktba.ajouterdoc(a);
        maktba.ajouterdoc(p);

        System.out.println("---------MAKTBA---------");
        maktba.inventaire();

        System.out.println("saisir un numerod'identification: ");
        Scanner s=new Scanner(System.in);
        int num = s.nextInt();

        System.out.println("---------MAKTBA apres suppression---------");
        maktba.supprimer(num);
        maktba.inventaire();

        
    }
}