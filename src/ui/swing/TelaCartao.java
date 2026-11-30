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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;

import model.Cartao;
import repositorio.Repositorio;
import servico.ServicoCartao;

public class TelaCartao {
	private JDialog frame;
	private JTable table;
	private JScrollPane scrollPane;
	private JButton button;
	private JButton button_1;
	private JButton button_2;
	private JButton button_3;
	private JLabel label;
	private JLabel label_1;
	private JLabel label_2;
	private JTextField textField;
	private JLabel label_3;
	private JFormattedTextField formattedTextField;
	private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	/**
	 * Launch the application.
	 */
	// execucao isolada, enquanto a TelaPrincipal nao existe
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					new TelaCartao();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public TelaCartao() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JDialog();
		frame.setResizable(false);
		frame.setModal(true);
		frame.setTitle("Cartão");
		frame.setBounds(100, 100, 560, 401);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent arg0) {
				try {
					Repositorio.conectar();
					listagem();
				} catch (Exception e) {
					label.setText(e.getMessage());
				}
			}

			@Override
			public void windowClosing(WindowEvent arg0) {
				System.out.println("fechando tela de cartão");
				try {
					Repositorio.desconectar();
				} catch (Exception e) {
					label.setText(e.getMessage());
				}
			}
		});

		scrollPane = new JScrollPane();
		scrollPane.setBounds(21, 21, 510, 165);
		frame.getContentPane().add(scrollPane);

		table = new JTable();
		table.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "Id", "Data", "Itens", "Valor" }) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});
		table.setGridColor(Color.BLACK);
		table.setFocusable(false);
		table.setBackground(Color.WHITE);
		table.setFillsViewportHeight(true);
		table.setRowSelectionAllowed(true);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setFont(new Font("Tahoma", Font.PLAIN, 14));
		scrollPane.setViewportView(table);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
		// evento click na linha da tabela
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				try {
					label.setText("");
					if (table.getSelectedRow() >= 0) {
						// copiar o cartão selecionado para formulario de edicao
						int id = (int) table.getValueAt(table.getSelectedRow(), 0);
						Cartao c = ServicoCartao.localizar(id);
						textField.setText(id + "");
						formattedTextField.setText(c.getData().format(formato));
					}
				} catch (Exception erro) {
					label.setText(erro.getMessage());
				}
			}
		});

		label = new JLabel("");
		label.setForeground(Color.RED);
		label.setBounds(21, 338, 510, 14);
		frame.getContentPane().add(label);

		label_1 = new JLabel("selecione uma linha para editar");
		label_1.setBounds(21, 189, 510, 14);
		frame.getContentPane().add(label_1);

		label_2 = new JLabel("id:");
		label_2.setHorizontalAlignment(SwingConstants.LEFT);
		label_2.setFont(new Font("Tahoma", Font.PLAIN, 11));
		label_2.setBounds(21, 215, 28, 14);
		frame.getContentPane().add(label_2);

		textField = new JTextField();
		textField.setFocusable(false);
		textField.setEditable(false);
		textField.setColumns(10);
		textField.setBounds(43, 212, 36, 20);
		frame.getContentPane().add(textField);

		label_3 = new JLabel("data:");
		label_3.setHorizontalAlignment(SwingConstants.RIGHT);
		label_3.setFont(new Font("Tahoma", Font.PLAIN, 11));
		label_3.setBounds(90, 215, 50, 14);
		frame.getContentPane().add(label_3);

		try {
			MaskFormatter mask = new MaskFormatter("##/##/####");
			mask.setPlaceholderCharacter('_');
			formattedTextField = new JFormattedTextField(mask);
			formattedTextField.setBounds(145, 212, 80, 20);
			frame.getContentPane().add(formattedTextField);
		} catch (ParseException e1) {
			label.setText(e1.getMessage());
		}

		button = new JButton("Criar");
		button.setToolTipText("cadastrar novo cartão");
		button.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				botaoCriar();
			}
		});
		button.setBounds(60, 305, 95, 23);
		frame.getContentPane().add(button);

		button_1 = new JButton("Atualizar");
		button_1.setToolTipText("atualizar cartão");
		button_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				botaoAtualizar();
			}
		});
		button_1.setBounds(170, 305, 95, 23);
		frame.getContentPane().add(button_1);

		button_2 = new JButton("Apagar");
		button_2.setToolTipText("apagar cartão");
		button_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				botaoApagar();
			}
		});
		button_2.setBounds(280, 305, 95, 23);
		frame.getContentPane().add(button_2);

		button_3 = new JButton("Limpar");
		button_3.setToolTipText("limpar o formulário");
		button_3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpar();
			}
		});
		button_3.setBounds(390, 305, 95, 23);
		frame.getContentPane().add(button_3);

		frame.setVisible(true);
	}

	public void listagem() {
		try {
			DefaultTableModel model = (DefaultTableModel) table.getModel();
			model.setRowCount(0); // apagar as linhas da tabela

			// inserir linhas no table
			List<Cartao> lista = ServicoCartao.listar();
			for (Cartao c : lista)
				model.addRow(new Object[] { (int) c.getId(), c.getData().format(formato), c.getListaDeItens().size(),
						String.format("%.2f", c.getValorCartao()) });

			label_1.setText("resultados: " + lista.size() + " cartões   - selecione uma linha para editar");
		} catch (Exception erro) {
			label.setText(erro.getMessage());
		}
	}

	public void botaoCriar() {
		try {
			label.setText("");
			String data = formattedTextField.getText().trim();
			Cartao c = ServicoCartao.cadastrar(data);

			limpar();
			listagem();
			label.setText("cartão criado id=" + c.getId());
		} catch (Exception ex) {
			label.setText(ex.getMessage());
		}
	}

	public void botaoAtualizar() {
		try {
			label.setText("");
			if (textField.getText().isEmpty()) {
				label.setText("selecione um cartão");
				return;
			}

			int id = Integer.parseInt(textField.getText());
			String data = formattedTextField.getText().trim();

			ServicoCartao.alterar(id, data);

			limpar();
			listagem();
			label.setText("cartão atualizado id=" + id);
		} catch (Exception ex) {
			label.setText(ex.getMessage());
		}
	}

	public void limpar() {
		table.clearSelection();
		label.setText("");
		textField.setText("");
		formattedTextField.setValue(null);
	}

	public void botaoApagar() {
		try {
			label.setText("");
			if (textField.getText().isEmpty()) {
				label.setText("selecione um cartão");
				return;
			}

			int id = Integer.parseInt(textField.getText());

			Object[] options = { "Confirmar", "Cancelar" };
			int escolha = JOptionPane.showOptionDialog(null, "Esta operação apagará o cartão " + id + " e seus itens", "Alerta",
					JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE, null, options, options[1]);
			if (escolha == JOptionPane.OK_OPTION) {
				ServicoCartao.apagar(id);
				limpar();
				listagem();
				label.setText("cartão excluído id=" + id);
			} else
				label.setText("exclusão cancelada id=" + id);

		} catch (Exception erro) {
			label.setText(erro.getMessage());
		}
	}
}
