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
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import model.Item;
import model.Produto;
import repositorio.Repositorio;
import servico.ServicoItem;
import servico.ServicoProduto;

public class TelaItem {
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
	private JLabel label_4;
	private JLabel label_5;
	private JTextField textField_1;
	private JTextField textField_2;
	private JComboBox<String> comboBox;
	private List<Produto> produtos = new ArrayList<>();

	/**
	 * Launch the application.
	 */
	// execucao isolada, enquanto a TelaPrincipal nao existe
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					new TelaItem();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public TelaItem() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JDialog();
		frame.setResizable(false);
		frame.setModal(true);
		frame.setTitle("Item");
		frame.setBounds(100, 100, 560, 401);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent arg0) {
				try {
					Repositorio.conectar();
					carregarProdutos();
					listagem();
				} catch (Exception e) {
					label.setText(e.getMessage());
				}
			}

			@Override
			public void windowClosing(WindowEvent arg0) {
				System.out.println("fechando tela de item");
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
		table.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "Id", "Cartão", "Produto", "Quantidade", "Valor" }) {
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
						// copiar o item selecionado para formulario de edicao
						int id = (int) table.getValueAt(table.getSelectedRow(), 0);
						Item i = ServicoItem.localizar(id);
						textField.setText(id + "");
						textField_1.setText(i.getCartao().getId() + "");
						textField_1.setEditable(false); // item nao muda de cartao
						comboBox.setSelectedItem(i.getProduto().getNome());
						textField_2.setText(String.format("%.3f", i.getQuantidade()));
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

		label_3 = new JLabel("id do cartão:");
		label_3.setHorizontalAlignment(SwingConstants.RIGHT);
		label_3.setFont(new Font("Tahoma", Font.PLAIN, 11));
		label_3.setBounds(90, 215, 80, 14);
		frame.getContentPane().add(label_3);

		textField_1 = new JTextField();
		textField_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		textField_1.setColumns(10);
		textField_1.setBounds(175, 212, 60, 20);
		frame.getContentPane().add(textField_1);

		label_4 = new JLabel("quantidade:");
		label_4.setHorizontalAlignment(SwingConstants.RIGHT);
		label_4.setFont(new Font("Tahoma", Font.PLAIN, 11));
		label_4.setBounds(300, 215, 80, 14);
		frame.getContentPane().add(label_4);

		textField_2 = new JTextField();
		textField_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		textField_2.setColumns(10);
		textField_2.setBounds(385, 212, 80, 20);
		frame.getContentPane().add(textField_2);

		label_5 = new JLabel("produto:");
		label_5.setHorizontalAlignment(SwingConstants.RIGHT);
		label_5.setFont(new Font("Tahoma", Font.PLAIN, 11));
		label_5.setBounds(90, 248, 80, 14);
		frame.getContentPane().add(label_5);

		comboBox = new JComboBox<>();
		comboBox.setBounds(175, 245, 200, 22);
		frame.getContentPane().add(comboBox);

		button = new JButton("Criar");
		button.setToolTipText("cadastrar novo item");
		button.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				botaoCriar();
			}
		});
		button.setBounds(60, 305, 95, 23);
		frame.getContentPane().add(button);

		button_1 = new JButton("Atualizar");
		button_1.setToolTipText("atualizar item");
		button_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				botaoAtualizar();
			}
		});
		button_1.setBounds(170, 305, 95, 23);
		frame.getContentPane().add(button_1);

		button_2 = new JButton("Apagar");
		button_2.setToolTipText("apagar item");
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

	public void carregarProdutos() {
		produtos = ServicoProduto.listar();
		comboBox.removeAllItems();
		for (Produto p : produtos)
			comboBox.addItem(p.getNome());
	}

	public void listagem() {
		try {
			DefaultTableModel model = (DefaultTableModel) table.getModel();
			model.setRowCount(0); // apagar as linhas da tabela

			// inserir linhas no table
			List<Item> lista = ServicoItem.listar();
			for (Item i : lista)
				model.addRow(new Object[] { (int) i.getId(), i.getCartao().getId(), i.getProduto().getNome(),
						String.format("%.3f", i.getQuantidade()), String.format("%.2f", i.getValorItem()) });

			label_1.setText("resultados: " + lista.size() + " itens   - selecione uma linha para editar");
		} catch (Exception erro) {
			label.setText(erro.getMessage());
		}
	}

	public void botaoCriar() {
		try {
			label.setText("");
			int idCartao = Integer.parseInt(textField_1.getText().trim());
			if (comboBox.getSelectedIndex() < 0) {
				label.setText("selecione um produto");
				return;
			}
			int idProduto = (int) produtos.get(comboBox.getSelectedIndex()).getId();
			double quantidade = Double.parseDouble(textField_2.getText().trim().replace(',', '.'));
			Item i = ServicoItem.cadastrar(idCartao, idProduto, quantidade);

			limpar();
			listagem();
			label.setText("item criado id=" + i.getId());
		} catch (Exception ex) {
			label.setText(ex.getMessage());
		}
	}

	public void botaoAtualizar() {
		try {
			label.setText("");
			if (textField.getText().isEmpty()) {
				label.setText("selecione um item");
				return;
			}

			int id = Integer.parseInt(textField.getText());
			if (comboBox.getSelectedIndex() < 0) {
				label.setText("selecione um produto");
				return;
			}
			int idProduto = (int) produtos.get(comboBox.getSelectedIndex()).getId();
			double quantidade = Double.parseDouble(textField_2.getText().trim().replace(',', '.'));

			ServicoItem.alterar(id, idProduto, quantidade);

			limpar();
			listagem();
			label.setText("item atualizado id=" + id);
		} catch (Exception ex) {
			label.setText(ex.getMessage());
		}
	}

	public void limpar() {
		table.clearSelection();
		label.setText("");
		textField.setText("");
		textField_1.setText("");
		textField_1.setEditable(true);
		textField_2.setText("");
	}

	public void botaoApagar() {
		try {
			label.setText("");
			if (textField.getText().isEmpty()) {
				label.setText("selecione um item");
				return;
			}

			int id = Integer.parseInt(textField.getText());

			Object[] options = { "Confirmar", "Cancelar" };
			int escolha = JOptionPane.showOptionDialog(null, "Esta operação apagará o item " + id, "Alerta",
					JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE, null, options, options[1]);
			if (escolha == JOptionPane.OK_OPTION) {
				ServicoItem.apagar(id);
				limpar();
				listagem();
				label.setText("item excluído id=" + id);
			} else
				label.setText("exclusão cancelada id=" + id);

		} catch (Exception erro) {
			label.setText(erro.getMessage());
		}
	}
}
