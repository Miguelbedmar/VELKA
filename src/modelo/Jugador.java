package modelo;

import java.awt.RenderingHints.Key;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

import controlador.TecladoControlador;
import vista.JLabelFinJuego;
import vista.JPanell1Juego;

public class Jugador extends Personaje implements Runnable {
    private final int altura = 64;
    private final int ancho = 48;
    // ATRIBUTOS DEL JUGADOR
    private int vida;
    private int velocidad;
    private boolean suelo;
    private boolean movimiento;
    private boolean movimientoDerecha;
    private boolean escalada;
    private boolean daniop;
    private boolean entrarPorta;
    private boolean danioRecibir = false;
    private int contadorDanio = 0;
    // ATRIBUTOS ANIMACIONES.

    private BufferedImage[] idle;
    private BufferedImage[] correr;
    private BufferedImage[] salto;
    private BufferedImage[] escala;
    private BufferedImage[] danio;
    private BufferedImage[] porta;

    private int spriteActual;
    private int contadorFra;
    private String posturaActual;

    private int velocidaCaida;
    private final int gravedad = 1;

    // ATRIBUTO ADICIONAL
    private JPanell1Juego juego;
    private JLabelFinJuego finalJuego;
    private TecladoControlador teclado;

    // CONSTRUCTOR JUGADOR.
    public Jugador(JPanell1Juego juego) throws IOException {
        this.juego = juego;
        vida = 3;
        velocidad = 5;
        suelo = false;
        entrarPorta = false;
        x = 215;
        y = 350;
        posturaActual = "IDLE";
        contadorFra = 0;
        spriteActual = 0;

        // INICIALIZACION DE LOS SPRITES
        idle = new BufferedImage[4];
        correr = new BufferedImage[6];
        salto = new BufferedImage[3];
        escala = new BufferedImage[3];
        danio = new BufferedImage[4];
        porta = new BufferedImage[3];
        asignarsprites();

    }

    private void asignarsprites() throws IOException {

        // ASIGNAR SPRITES DE INACTIVIDAD
        idle[0] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/IDLE/IDLE0.png"));
        idle[1] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/IDLE/IDLE1.png"));
        idle[2] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/IDLE/IDLE2.png"));
        idle[3] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/IDLE/IDLE3.png"));

        // ASIGNAR SPRITES DE CORRER
        correr[0] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/CORRER/CORRER0.png"));
        correr[1] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/CORRER/CORRER1.png"));
        correr[2] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/CORRER/CORRER2.png"));
        correr[3] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/CORRER/CORRER3.png"));
        correr[4] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/CORRER/CORRER4.png"));
        correr[5] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/CORRER/CORRER5.png"));

        // ASIGNAR SPRITES DE SALTO
        salto[0] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/SALTO/SALTO0.png"));
        salto[1] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/SALTO/SALTO1.png"));
        salto[2] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/SALTO/SALTO2.png"));
        // ASIGNA SPRITES DE ESCALA
        escala[0] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/ESCALA/ESCALA0.png"));
        escala[1] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/ESCALA/ESCALA1.png"));
        escala[2] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/ESCALA/ESCALA2.png"));
        // ASIGNACION SPRITES DE DANIO.
        danio[0] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/DANIO/DANIO0.png"));
        danio[1] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/DANIO/DANIO1.png"));
        danio[2] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/DANIO/DANIO2.png"));
        danio[3] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/DANIO/DANIO3.png"));
        // ASIGNACION SPRITES DE PORTAL
        porta[0] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/PORTA/PORTA0.png"));
        porta[1] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/PORTA/PORTA1.png"));
        porta[2] = ImageIO.read(getClass().getResource("/recursos/SPRITESJUGADOR2/PORTA/PORTA2.png"));

    }

    public BufferedImage getspriteActual() {
        BufferedImage[] frame = framesDe(posturaActual);
        return frame[spriteActual % frame.length];
    }

    /*
     * Este metodo se encarga de detectar la colison del jugador para eso se
     * determina que un jugador tiene varias colisones en las diferentes
     * dirrecciones arriba para techo abajo suelo izquierda y derecha para paredes.
     */
    public boolean comprobarColision() {

        return juego.hayColision(x, y + altura) || juego.hayColision(x + ancho - 1, y + altura);
    }


    @Override
    public void run() { // Ejecucion de hilos llamando al metodo gravedad
        while (true) {
            gravedad();
            recogerColeccionable();
            actualizarsprite();
            if (teclado != null && teclado.isDerechapress())

                moverDerecha();
            if (teclado != null && teclado.isIzquierdapress())

                moverIzquierda();
            if (teclado != null && teclado.isEscalapress())
                escalada();
            if (teclado != null && teclado.isArribapress() && posturaActual.equals("ESCALA"))
                y -= velocidad;

            if (teclado != null && teclado.isAbajopress() && posturaActual.equals("ESCALA"))
                y += velocidad;

            try {
                Thread.sleep(16);
                juego.repaint();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void gravedad() { // El metodo graveda calcula a que velocidad cae el jugador de un altura
        if (posturaActual.equals("ESCALA"))
            return;
        if (y > 800) {
            recibirdanio();
        }

        velocidaCaida += gravedad;
        int nuy = y + velocidaCaida; // teniendo en cuenta la teoria de la gravedad

        if (juego.finJuego(x, y + altura) || juego.finJuego(x + ancho - 1, y + altura)) {
            juego.mostrarFinalizacionJuego();
        }

        if (juego.portalNext(x, y + altura) || juego.portalNext(x + ancho - 1, y + altura)) {
            int roomActual = juego.getMapaModelo().getRoomActual();

            juego.getMapaModelo().setRoomActual(roomActual + 1);
            juego.cargarColeccionable();

            x = 215;
            y = 310;
            velocidaCaida = 0;
            return;
        }
        if (velocidad >= 0 && (juego.tileSolido(x, y + altura) || (juego.tileSolido(x + ancho - 1, y + altura)))) {
            suelo = true;
            velocidaCaida = 0;
            y = (nuy + altura) / juego.getTilesi() * juego.getTilesi() - altura;

            if (juego.danio(x, y + altura) || juego.danio(x + ancho - 1, y + altura)) {
                recibirdanio();
            }

        } else {
            y = nuy;
            suelo = false;
        }

    }

    // METODO COLECCIONABLE
    public void recogerColeccionable() {
        for (Coleccionable c : juego.getColeccionable()) {
            if (!c.isAdquirido() && Math.abs(x - c.getX()) < juego.getTilesi()
                    && Math.abs(y - c.getY()) < juego.getTilesi()) {
                c.setAdquirido(true);

            }
        }
    }

    // METODOS DE MOVIMIENTO DEL JUGADOR

    public void moverDerecha() {

        movimiento = true;
        movimientoDerecha = true;

        if (!juego.colisonde(x, y)) {
            x += velocidad;
        }
    }

    public void moverIzquierda() {
        movimiento = true;
        movimientoDerecha = false;

        if (!juego.colisonizq(x, y)) {

            x -= velocidad;

        }
    }

    public void salto() {

        if (suelo) {
            velocidaCaida = -28;
            suelo = false;
        }
    }

    public void escalada() {

        if (juego.torreCerca(x - 1, y) || juego.torreCerca(x + ancho, y)) {

            posturaActual = "ESCALA";
            suelo = false;
            velocidaCaida = 0;
        } else {
            posturaActual = "IDLE";
        }

    }

    private BufferedImage[] framesDe(String posturaJugador) {
        switch (posturaJugador) {
            case "IDLE":
                return idle;
            case "CORRER":
                return correr;
            case "SALTO":
                return salto;
            case "ESCALA":
                return escala;
            case "DANIO":
                return danio;
            case "PORTA":
                return porta;
            default:
                return idle;
        }
    }

    // METODO QUE SE ENCARGARA DE ACTUALIZAS EL SPRITE DEL JUGADOR .
    private void actualizarsprite() {
        String nuevaPostura;

        if (!suelo)
            nuevaPostura = "SALTO";
        else if (movimiento)
            nuevaPostura = "CORRER";
        else if (danioRecibir)
            nuevaPostura = "DANIO";
        else if (entrarPorta)
            nuevaPostura = "PORTA";
        else
            nuevaPostura = "IDLE";


        if (!nuevaPostura.equals(posturaActual)) {
            spriteActual = 0;
            contadorFra = 0;
            posturaActual = nuevaPostura;
        }
        contadorFra++;

        if (contadorFra >= 8) {
            contadorFra = 0;
            spriteActual = (spriteActual + 1) % framesDe(posturaActual).length;
        }
    }

    public void recibirdanio() {
        vida--;
        x = 215; // Spawn del jugador
        y = 350;
        velocidaCaida = 0;

        if (vida == 0) {
            danioRecibir = false;
            vida = 5;
            x = 215;
            y = 350;

        }
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public boolean isSuelo() {
        return suelo;
    }

    public void setSuelo(boolean suelo) {
        this.suelo = suelo;
    }

    public BufferedImage[] getIdle() {
        return idle;
    }

    public void setIdle(BufferedImage[] idle) {
        this.idle = idle;
    }

    public BufferedImage[] getCorrer() {
        return correr;
    }

    public void setCorrer(BufferedImage[] correr) {
        this.correr = correr;
    }

    public BufferedImage[] getSalto() {
        return salto;
    }

    public void setSalto(BufferedImage[] salto) {
        this.salto = salto;
    }

    public BufferedImage[] getEscala() {
        return escala;
    }

    public void setEscala(BufferedImage[] escala) {
        this.escala = escala;
    }

    public BufferedImage[] getDanio() {
        return danio;
    }

    public void setDanio(BufferedImage[] danio) {
        this.danio = danio;
    }

    public BufferedImage[] getPorta() {
        return porta;
    }

    public void setPorta(BufferedImage[] porta) {
        this.porta = porta;
    }

    public int getSpriteActual() {
        return spriteActual;
    }

    public void setSpriteActual(int spriteActual) {
        this.spriteActual = spriteActual;
    }

    public int getContadorFra() {
        return contadorFra;
    }

    public void setContadorFra(int contadorFra) {
        this.contadorFra = contadorFra;
    }

    public String getPosturaActual() {
        return posturaActual;
    }

    public void setPosturaActual(String posturaActual) {
        this.posturaActual = posturaActual;
    }

    public boolean isMovimiento() {
        return movimiento;
    }

    public void setMovimiento(boolean movimiento) {
        this.movimiento = movimiento;
    }

    public TecladoControlador getTeclado() {
        return teclado;
    }

    public void setTeclado(TecladoControlador teclado) {
        this.teclado = teclado;
    }

    public boolean isMovimientoDerecha() {
        return movimientoDerecha;
    }

    public void setMovimientoDerecha(boolean movimientoDerecha) {
        this.movimientoDerecha = movimientoDerecha;
    }

    public int getVelocidaCaida() {
        return velocidaCaida;
    }

    public void setVelocidaCaida(int velocidaCaida) {
        this.velocidaCaida = velocidaCaida;
    }

    public JPanell1Juego getJuego() {
        return juego;
    }

    public void setJuego(JPanell1Juego juego) {
        this.juego = juego;
    }

    public int getAltura() {
        return altura;
    }

    public int getAncho() {
        return ancho;
    }

    public int getGravedad() {
        return gravedad;
    }

    public boolean isEscalada() {
        return escalada;
    }

    public void setEscalada(boolean escalada) {
        this.escalada = escalada;
    }

    public boolean isDaniop() {
        return daniop;
    }

    public void setDaniop(boolean daniop) {
        this.daniop = daniop;
    }

}
