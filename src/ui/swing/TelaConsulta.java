/**********************************
 * IFPB - Curso Superior de Sistemas para Internet
 * Persistencia de Objetos
 * Prof. Fausto Maranhão Ayres
 **********************************/
package ui.swing;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.ParseException;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;

import model.Cartao;
import model.Item;
import repositorio.Repositorio;
import servico.ServicoCartao;
import servico.ServicoItem;

public class TelaConsulta {
	private JDialog frame;
	private JTable table;
	private JScrollPane scrollPane;
	private JButton button_1;
	private JButton button_2;
	private JButton button_3;
	private JLabel label;
	private JLabel label_1;
	private JLabel label_2;
	private JLabel label_3;
	private JLabel label_4;
	private JTextField textField;
	private JTextField textField_1;
	private JFormattedTextField formattedTextField;
	private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					new TelaConsulta();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public TelaConsulta() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JDialog();
		frame.setResizable(false);
		frame.setModal(true);
		frame.setTitle("Consultas");
		frame.setBounds(100, 100, 560, 401);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent arg0) {
				try {
					Repositorio.conectar();
				} catch (Exception e) {
					label.setText(e.getMessage());
				}
			}

			@Override
			public void windowClosing(WindowEvent arg0) {
				System.out.println("fechando tela de consultas");
				try {
					Repositorio.desconectar();
				} catch (Exception e) {
					label.setText(e.getMessage());
				}
			}
		});

		label_1 = new JLabel("cartões na data:");
		label_1.setHorizontalAlignment(SwingConstants.RIGHT);
		label_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		label_1.setBounds(21, 16, 180, 14);
		frame.getContentPane().add(label_1);

		try {
			MaskFormatter mask = new MaskFormatter("##/##/####");
			mask.setPlaceholderCharacter('_');
			formattedTextField = new JFormattedTextField(mask);
			formattedTextField.setBounds(210, 13, 90, 20);
			frame.getContentPane().add(formattedTextField);
		} catch (ParseException e1) {
			e1.printStackTrace();
		}

		button_1 = new JButton("Consultar");
		button_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				botaoCartoesPorData();
			}
		});
		button_1.setBounds(320, 12, 110, 23);
		frame.getContentPane().add(button_1);

		label_2 = new JLabel("itens do cartão (id):");
		label_2.setHorizontalAlignment(SwingConstants.RIGHT);
		label_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		label_2.setBounds(21, 48, 180, 14);
		frame.getContentPane().add(label_2);

		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(210, 45, 90, 20);
		frame.getContentPane().add(textField);

		button_2 = new JButton("Consultar");
		button_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				botaoItensDoCartao();
			}
		});
		button_2.setBounds(320, 44, 110, 23);
		frame.getContentPane().add(button_2);

		label_3 = new JLabel("cartões com mais de N itens:");
		label_3.setHorizontalAlignment(SwingConstants.RIGHT);
		label_3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		label_3.setBounds(21, 80, 180, 14);
		frame.getContentPane().add(label_3);

		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(210, 77, 90, 20);
		frame.getContentPane().add(textField_1);

		button_3 = new JButton("Consultar");
		button_3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				botaoCartoesComMaisItens();
			}
		});
		button_3.setBounds(320, 76, 110, 23);
		frame.getContentPane().add(button_3);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(21, 112, 510, 200);
		frame.getContentPane().add(scrollPane);

		table = new JTable();
		table.setModel(new DefaultTableModel(new String[] { "Id", "Data", "Itens", "Valor" }, 0));
		table.setGridColor(Color.BLACK);
		table.setFocusable(false);
		table.setBackground(Color.WHITE);
		table.setFillsViewportHeight(true);
		table.setFont(new Font("Tahoma", Font.PLAIN, 14));
		table.setDefaultEditor(Object.class, null); // somente leitura
		scrollPane.setViewportView(table);

		label_4 = new JLabel("");
		label_4.setBounds(21, 316, 510, 14);
		frame.getContentPane().add(label_4);

		label = new JLabel("");
		label.setForeground(Color.RED);
		label.setBounds(21, 338, 510, 14);
		frame.getContentPane().add(label);

		frame.setVisible(true);
	}

	// quais os cartoes na data X
	public void botaoCartoesPorData() {
		try {
			limparResultado();
			listarCartoes(ServicoCartao.listarPorData(formattedTextField.getText().trim()));
		} catch (Exception erro) {
			label.setText(erro.getMessage());
		}
	}

	// quais os itens do cartao X
	public void botaoItensDoCartao() {
		try {
			limparResultado();
			int id = Integer.parseInt(textField.getText().trim());
			List<Item> lista = ServicoItem.listarPorCartao(id);

			DefaultTableModel model = new DefaultTableModel(new String[] { "Id", "Produto", "Quantidade", "Valor" }, 0);
			for (Item i : lista)
				model.addRow(new Object[] { i.getId(), i.getProduto().getNome(),
						String.format("%.3f", i.getQuantidade()), String.format("%.2f", i.getValorItem()) });
			table.setModel(model);

			label_4.setText("resultados: " + lista.size() + " itens");
		} catch (Exception erro) {
			label.setText(erro.getMessage());
		}
	}

	// quais os cartoes com mais de X itens
	public void botaoCartoesComMaisItens() {
		try {
			limparResultado();
			int x = Integer.parseInt(textField_1.getText().trim());
			listarCartoes(ServicoCartao.listarComMaisDeItens(x));
		} catch (Exception erro) {
			label.setText(erro.getMessage());
		}
	}

	private void limparResultado() {
		label.setText("");
		label_4.setText("");
		((DefaultTableModel) table.getModel()).setRowCount(0);
	}

	private void listarCartoes(List<Cartao> lista) {
		DefaultTableModel model = new DefaultTableModel(new String[] { "Id", "Data", "Itens", "Valor" }, 0);
		for (Cartao c : lista)
			model.addRow(new Object[] { c.getId(), c.getData().format(formato), c.getListaDeItens().size(),
					String.format("%.2f", c.getValorCartao()) });
		table.setModel(model);

		label_4.setText("resultados: " + lista.size() + " cartões");
	}
}
