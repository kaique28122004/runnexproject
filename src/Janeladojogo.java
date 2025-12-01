import javax.swing.JFrame;

public class Janeladojogo extends JFrame{
 public Janeladojogo(){
     this.setTitle("kaique");
     this.setDefaultCloseOperation(EXIT_ON_CLOSE);
     this.setResizable(false);

     this.add(new Teladojogo());

     this.pack();
     this.setLocationRelativeTo(null);
  this.setVisible(true);


 }



}
