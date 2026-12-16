package entrega1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Entrega1 {

	private JFrame frmTienda;
	private JTextField textField1;
	private JTextField textField2;
	private JTextField textField3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Entrega1 window = new Entrega1();
					window.frmTienda.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Entrega1() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setTitle("Tienda");
		frmTienda.getContentPane().setForeground(new Color(0, 0, 0));
		frmTienda.getContentPane().setBackground(new Color(143, 240, 164));
		frmTienda.setBounds(100, 100, 450, 300);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTienda.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Camisetas:");
		lblNewLabel.setBounds(43, 42, 71, 17);
		frmTienda.getContentPane().add(lblNewLabel);
		
		JLabel lblPantlones = new JLabel("Pantalones:");
		lblPantlones.setBounds(43, 91, 71, 17);
		frmTienda.getContentPane().add(lblPantlones);
		
		JLabel lblChaquetas = new JLabel("Chaquetas:");
		lblChaquetas.setBounds(43, 141, 71, 17);
		frmTienda.getContentPane().add(lblChaquetas);
		
		JButton btnMenos1 = new JButton("-");
		btnMenos1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnMenos1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int cam;
				String camTxt;
				
				cam=Integer.parseInt(textField1.getText());
				cam--;
				camTxt=String.valueOf(cam);
				
				textField1.setText(camTxt);
				
			}
		});
		btnMenos1.setBounds(119, 37, 44, 27);
		frmTienda.getContentPane().add(btnMenos1);
		
		JButton btnMenos2 = new JButton("-");
		btnMenos2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int pant;
				String pantTxt;
				
				pant=Integer.parseInt(textField2.getText());
				pant--;
				pantTxt=String.valueOf(pant);
				
				textField2.setText(pantTxt);
			}
		});
		btnMenos2.setBounds(119, 86, 44, 27);
		frmTienda.getContentPane().add(btnMenos2);
		
		JButton btnMenos3 = new JButton("-");
		btnMenos3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int chaq;
				String chaqTxt;
				
				chaq=Integer.parseInt(textField3.getText());
				chaq--;
				chaqTxt=String.valueOf(chaq);
				
				textField3.setText(chaqTxt);
			}
		});
		btnMenos3.setBounds(119, 136, 44, 27);
		frmTienda.getContentPane().add(btnMenos3);
		
		JButton btnMas1 = new JButton("+");
		btnMas1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int cam;
				String camTxt;
				
				cam=Integer.parseInt(textField1.getText());
				cam++;
				camTxt=String.valueOf(cam);
				
				textField1.setText(camTxt);
			}
		});
		btnMas1.setBounds(230, 37, 44, 27);
		frmTienda.getContentPane().add(btnMas1);
		
		textField1 = new JTextField();
		textField1.setText("0");
		textField1.setBounds(174, 37, 44, 27);
		frmTienda.getContentPane().add(textField1);
		textField1.setColumns(10);
		
		textField2 = new JTextField();
		textField2.setText("0");
		textField2.setColumns(10);
		textField2.setBounds(175, 86, 44, 27);
		frmTienda.getContentPane().add(textField2);
		
		textField3 = new JTextField();
		textField3.setText("0");
		textField3.setColumns(10);
		textField3.setBounds(175, 136, 44, 27);
		frmTienda.getContentPane().add(textField3);
		
		JButton btnMas2 = new JButton("+");
		btnMas2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int pant;
				String pantTxt;
				
				pant=Integer.parseInt(textField2.getText());
				pant++;
				pantTxt=String.valueOf(pant);
				
				textField2.setText(pantTxt);
			}
		});
		btnMas2.setBounds(230, 86, 44, 27);
		frmTienda.getContentPane().add(btnMas2);
		
		JButton btnMas3 = new JButton("+");
		btnMas3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int chaq;
				String chaqTxt;
				
				chaq=Integer.parseInt(textField3.getText());
				chaq++;
				chaqTxt=String.valueOf(chaq);
				
				textField3.setText(chaqTxt);
			}
		});
		btnMas3.setBounds(230, 136, 44, 27);
		frmTienda.getContentPane().add(btnMas3);
		
		JLabel lblPrecioCami = new JLabel("(10€ cada una)");
		lblPrecioCami.setBounds(292, 42, 106, 17);
		frmTienda.getContentPane().add(lblPrecioCami);
		
		JLabel lblPrecioPant = new JLabel("(15€ cada uno)");
		lblPrecioPant.setBounds(292, 91, 106, 17);
		frmTienda.getContentPane().add(lblPrecioPant);
		
		JLabel lblPrecioChaq = new JLabel("(35€ cada una)");
		lblPrecioChaq.setBounds(292, 141, 106, 17);
		frmTienda.getContentPane().add(lblPrecioChaq);
		
		JLabel label = new JLabel("0");
		label.setBounds(155, 225, 60, 17);
		frmTienda.getContentPane().add(label);
		
		JButton btnComprar = new JButton("Comprar");
		btnComprar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int preCam, prePant, preChaq;
				String totalTxt;
				
				preCam=Integer.parseInt(textField1.getText());
				prePant=Integer.parseInt(textField2.getText());
				preChaq=Integer.parseInt(textField3.getText());
				preChaq*=35;
				preCam*=10;
				prePant*=15;
				
				
				totalTxt=String.valueOf(preCam + prePant + preChaq);
				
				label.setText(totalTxt);
				
			}
		});
		btnComprar.setBounds(145, 175, 105, 27);
		frmTienda.getContentPane().add(btnComprar);
		
		JLabel lblTotal = new JLabel("Total:");
		lblTotal.setBounds(83, 225, 60, 17);
		frmTienda.getContentPane().add(lblTotal);
		
		
		
		JLabel label_1 = new JLabel("€");
		label_1.setBounds(214, 225, 60, 17);
		frmTienda.getContentPane().add(label_1);
	}
}
