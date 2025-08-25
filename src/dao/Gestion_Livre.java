package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Livre;
import dao.Cnx_Manager;

public class Gestion_Livre {

	Livre[] livres;
	int nbr_livre;
	//int nbr_init;
//////////////////////////////////

	private static final String URL = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=Bibliothéque;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";
	

//////////////////////////////////
	
	   public Gestion_Livre() {
	        this.livres = new Livre[100];
	        this.nbr_livre = 0;
	        //this.nbr_init=0;
	    }
	   public void afficherlivre() {
	        System.out.println("=== Liste les livres ===");
	        for (int i = 0; i < nbr_livre; i++) {
	            System.out.println( "- " + livres[i].toString());
	        }
	    }
	   
	   public boolean ajouterLivre(Livre livre) {
	        if (nbr_livre < 100 && livre != null) 
	        {
	            livres[nbr_livre] = livre;
	            nbr_livre++;
	            return true;
	        }
	        return false;
	    }
	   public int getnbr() {
		    return nbr_livre;
		  }
	   
	   
	   
	  
	   
	   
	   /*public int getnbi() {
		    return nbr_init;
		  }*/
	   
	   public void setnbr(int nbr_livre)
	   {
		   this.nbr_livre=nbr_livre;
	   }
	   /*public void setnbi(int nbr_init)
	   {
		   this.nbr_init=nbr_init;
	   }	 */  
	   
	   public void AjouterTitre(String nouveauTitre, int i) {
		    
		   livres[i].setTitre(nouveauTitre);  
		}
	   
	   public void AjouterAuteur(String nouveauTitre, int i) 
	   {
		    
	        livres[i].setAuteur(nouveauTitre);  
	   }
	   public void AjouterISBN(String nouveauTitre,int i) {
		    
	        livres[i].setISBN(nouveauTitre);  
	}
	   public void AjouterAnn_pub(int nouveauTitre,int i) {
		    
	        livres[i].setAnn_pub(nouveauTitre);  
	}
	   public void AjouterGenre(String nouveauTitre,int i) {
		    
	        livres[i].setGenre(nouveauTitre);  
	}
	   

	   public boolean rechercheLivreParTitre(String Titrev,int N) 
	   {
		   for (int i=0 ; i<N;i++)
			   
		   {
			   if (livres[i].titre != null && livres[i].titre.equalsIgnoreCase(Titrev))
			   {
				   //int I=i+1;
				   System.out.println(livres[i].toString());
				   return true;
			   }
		   
		   }
		   return false;
		}
	   
	   
	   
	   public boolean modifierTitreParIndex(int index, String nouveauTitre) {
		    if (index >= 0 && index < nbr_livre) {
		        livres[index].setTitre(nouveauTitre);
		        return true;
		    }
		    return false;
		}
	   
	   public boolean modifierauteurParIndex(int index, String nouveauauteur) {
		    if (index >= 0 && index < nbr_livre) {
		        livres[index].setAuteur(nouveauauteur);
		        return true;
		    }
		    return false;
		}	   
	   
	   public boolean modifierISBNParIndex(int index, String nouveauISBN) {
		    if (index >= 0 && index < nbr_livre) {
		        livres[index].setISBN(nouveauISBN);
		        return true;
		    }
		    return false;
		}
	   public boolean modifierAnn_pubParIndex(int index, int nouvelleAnn_pub) {
		    if (index >= 0 && index < nbr_livre) {
		        livres[index].setAnn_pub(nouvelleAnn_pub);
		        return true;
		    }
		    return false;
		}
	   
	   public boolean modifierGenreParIndex(int index, String nouveauGenre) {
		    if (index >= 0 && index < nbr_livre) {
		        livres[index].setGenre(nouveauGenre);
		        return true;
		    }
		    return false;
		}
	   
	   public boolean supprimerParIndex(int index) {
		    if (index >= 0 && index < nbr_livre) {
		        for (int i = index; i < nbr_livre - 1; i++) {
		            livres[i] = livres[i + 1];
		        }
		        livres[nbr_livre - 1] = null;
		        nbr_livre--;
		        return true;
		    }
		    return false;
		}
	   
	   /////////JDBC//////////////////////////////////////////////////
 
	   private Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(URL);
	    }
	   
	   //ajouter un livre a la base de donnée
	   public boolean ajouterLivreDB(Livre livre) {
	        String sql = "INSERT INTO Livres (titre, auteur, ISBN, ann_pub, genre) VALUES (?, ?, ?, ?, ?)";
	        try (Connection conn = getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            stmt.setString(1, livre.getTitre());
	            stmt.setString(2, livre.getAuteur());
	            stmt.setString(3, livre.getISBN());
	            stmt.setInt(4, livre.getAnn_pub());
	            stmt.setString(5, livre.getGenre());
	            stmt.executeUpdate();
	            System.out.println("Livre ajouté à la base de données.");
	            return true;
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	   
	   
	   
	   /** Retrieve all books from the database */
	    public List<Livre> getAllLivresDB() {
	        List<Livre> result = new ArrayList<>();
	        String sql = "SELECT * FROM Livres";
	        try (Connection conn = getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            while (rs.next()) {
	                result.add(new Livre(
	                        //rs.getString("titre"),
	                        //rs.getString("auteur"),
	                        //rs.getString("ISBN"),
	                        //rs.getInt("Ann_pub"),
	                        //rs.getString("genre")
	                ));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return result;
	    }

	    /** Remove a book from the database by its ID */
	    public boolean supprimerLivreDB(int id) {
	        String sql = "DELETE FROM Livres WHERE id=?";
	        try (Connection conn = getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            stmt.setInt(1, id);
	            return stmt.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }

	    /** Update a book in the database by its ID */
	    public boolean modifierLivreDB(int id, Livre livre) {
	        String sql = "UPDATE Livres SET titre=?, auteur=?, ISBN=?, ann_pub=?, genre=? WHERE id=?";
	        try (Connection conn = getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            stmt.setString(1, livre.getTitre());
	            stmt.setString(2, livre.getAuteur());
	            stmt.setString(3, livre.getISBN());
	            stmt.setInt(4, livre.getAnn_pub());
	            stmt.setString(5, livre.getGenre());
	            stmt.setInt(6, id);
	            return stmt.executeUpdate() > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }	
	   
	   
	   
	   
	/*   public void setTitre(String titre) {
	
		  }*/
	   
	   /////
	   /*public Livre rechercherParNom(String nom) {
	        for (int i = 0; i < nbr_livre; i++) {
	            if (livres[i].getTitre() != null && 
	                livres[i].getTitre().equalsIgnoreCase(nom)) {
	                return livres[i];
	            }
	        }
	        return null;
	    }*/
}
