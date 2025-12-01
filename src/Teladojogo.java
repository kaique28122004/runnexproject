import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Teladojogo extends JPanel implements ActionListener {

    public Timer temporizador;

    public int bolinhahorizontal = 50;
    public int bolinha = 50;
    public int chao = 350;

    // Agora inicia no chão → bolinha aparece na primeira atualização
    public int bolinhavertical = chao - bolinha;

    public int velocidadey = 0;
    public int gravidade = 1;
    public boolean noChao = true;

    public int largura = 40;
    public int altura = 50;

    public int obstaculox = 600;
    public int obstaculoy = chao - altura;

    public int pontos = 0;
    public boolean contousPontos = false;

    public Teladojogo() {
        this.setPreferredSize(new Dimension(800, 400));
        this.setBackground(Color.WHITE);

        temporizador = new Timer(16, this);
        temporizador.start();

        this.setFocusable(true);

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    pular();
                }
            }
        });
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        desenhar(g);
    }

    public void desenhar(Graphics g) {
        // Bolinha
        g.setColor(Color.BLACK);
        g.fillOval(bolinhahorizontal, bolinhavertical, bolinha, bolinha);

        // Chão
        g.setColor(Color.GREEN);
        g.fillRect(0, chao, 800, 50);

        // Obstáculo
        g.setColor(Color.RED);
        g.fillRect(obstaculox, obstaculoy, largura, altura);

        // Pontuação
        g.setColor(Color.BLUE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Pontos: " + pontos, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        logica();
        gravidade();
        pontuacao();
        colisao();
        repaint();
    }

    public void logica() {
        obstaculox -= 4;

        if (obstaculox + largura < 0) {
            obstaculox = 800;
        }
    }

    public void pular() {
        if (noChao) {
            velocidadey = -20;
            noChao = false;
        }
    }

    public void gravidade() {
        velocidadey += gravidade;
        bolinhavertical += velocidadey;

        if (bolinhavertical < 0) {
            bolinhavertical = 0;
            velocidadey = 0;
        }

        if (bolinhavertical + bolinha >= chao) {
            bolinhavertical = chao - bolinha;
            velocidadey = 0;
            noChao = true;
        }
    }

    public void colisao() {
        boolean colisaoHorizontal = bolinhahorizontal + bolinha > obstaculox &&
                bolinhahorizontal < obstaculox + largura;

        boolean colisaoVertical = bolinhavertical + bolinha > obstaculoy &&
                bolinhavertical < obstaculoy + altura;

        if (colisaoHorizontal && colisaoVertical) {
            bolinhahorizontal = 50;
            bolinhavertical = chao - bolinha;
            obstaculox = 800;

            velocidadey = 0;
            noChao = true;

            pontos = 0;
            System.out.println("VOCÊ PERDEU!");
        }
    }

    public void pontuacao() {
        if (obstaculox + largura < bolinhahorizontal && !contousPontos) {
            pontos++;
            contousPontos = true;
            System.out.println("Pontos: " + pontos);
        }

        if (obstaculox > bolinhahorizontal) {
            contousPontos = false;
        }
    }
}
