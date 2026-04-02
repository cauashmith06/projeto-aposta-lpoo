package view;

import controller.SistemaController;
import model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Comparator;

public class TelaPrincipal extends JFrame {
    private SistemaController controller;
    private JComboBox<Campeonato> comboCampeonatosCadastroClube;
    private JComboBox<Grupo> comboGruposCadastroParticipante;
    private JComboBox<Grupo> comboGruposClassificacao;
    private JComboBox<Participante> comboParticipantesApostas;
    private JComboBox<Campeonato> comboCampeonatosPartida;
    private JComboBox<Clube> comboMandante;
    private JComboBox<Clube> comboVisitante;
    private JComboBox<Partida> comboPartidasApostas;
    private JComboBox<Partida> comboPartidasAdmin;
    private JTable tabelaClassificacao;
    private JComboBox<Clube> comboClubesGlobais;

    private Font fonteTitulo = new Font("Segoe UI", Font.BOLD, 18);
    private Font fonteNormal = new Font("Segoe UI", Font.PLAIN, 14);

    public TelaPrincipal(SistemaController controller) {
        this.controller = controller;
        setTitle("Sistema de Gestão de Apostas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        comboGruposCadastroParticipante = new JComboBox<>();
        comboGruposClassificacao = new JComboBox<>();
        comboParticipantesApostas = new JComboBox<>();
        estilizarCombo(comboGruposCadastroParticipante);
        estilizarCombo(comboGruposClassificacao);
        estilizarCombo(comboParticipantesApostas);

        comboCampeonatosCadastroClube = new JComboBox<>();
        comboCampeonatosPartida = new JComboBox<>();
        comboMandante = new JComboBox<>();
        comboVisitante = new JComboBox<>();
        comboParticipantesApostas = new JComboBox<>();
        comboPartidasApostas = new JComboBox<>();
        comboPartidasAdmin = new JComboBox<>();
        comboGruposCadastroParticipante = new JComboBox<>();
        comboGruposClassificacao = new JComboBox<>();
        comboCampeonatosCadastroClube = new JComboBox<>();
        estilizarCombo(comboCampeonatosPartida);
        estilizarCombo(comboMandante);
        estilizarCombo(comboVisitante);
        estilizarCombo(comboPartidasApostas);
        estilizarCombo(comboPartidasAdmin);
        estilizarCombo(comboCampeonatosCadastroClube);

        comboClubesGlobais = new JComboBox<>(controller.getClubesDisponiveisGlobais().toArray(new Clube[0]));
        estilizarCombo(comboClubesGlobais);

        JTabbedPane abas = new JTabbedPane();
        abas.setFont(fonteNormal);
        abas.addTab(" Campeonatos ", criarPainelCadastroCampeonato());
        abas.addTab(" Clubes ", criarPainelCadastroClube());
        abas.addTab(" Grupos ", criarPainelCadastroGrupo());
        abas.addTab(" Participantes ", criarPainelCadastroParticipante());
        abas.addTab(" Apostas ", criarPainelApostas());
        abas.addTab(" Resultados ", criarPainelResultados());
        abas.addTab(" Classificação ", criarPainelClassificacao());
        abas.addTab(" Partidas ", criarPainelCadastroPartida());

        add(abas);
    }

    private JPanel criarPainelCadastroPartida() {
        JPanel painelBase = new JPanel(new BorderLayout());
        painelBase.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel painelForm = new JPanel(new GridLayout(6, 2, 10, 15));

        JTextField txtDataHora = new JTextField("dd/MM/yyyy HH:mm");
        estilizarInput(txtDataHora);

        JButton btnSalvar = new JButton("Agendar Partida");
        estilizarBotao(btnSalvar);

        painelForm.add(new JLabel("Campeonato:"));
        painelForm.add(comboCampeonatosPartida);
        painelForm.add(new JLabel("Mandante:"));
        painelForm.add(comboMandante);
        painelForm.add(new JLabel("Visitante:"));
        painelForm.add(comboVisitante);
        painelForm.add(new JLabel("Data e Hora:"));
        painelForm.add(txtDataHora);
        painelForm.add(new JLabel());
        painelForm.add(btnSalvar);

        painelBase.add(criarTitulo("Agendamento de Partidas"), BorderLayout.NORTH);
        painelBase.add(painelForm, BorderLayout.CENTER);

        comboCampeonatosPartida.addActionListener(e -> {
            Campeonato camp = (Campeonato) comboCampeonatosPartida.getSelectedItem();
            comboMandante.removeAllItems();
            comboVisitante.removeAllItems();
            if (camp != null) {
                for (Clube c : camp.getClubes()) {
                    comboMandante.addItem(c);
                    comboVisitante.addItem(c);
                }
            }
        });

        btnSalvar.addActionListener(e -> {
            try {
                Campeonato camp = (Campeonato) comboCampeonatosPartida.getSelectedItem();
                Clube m = (Clube) comboMandante.getSelectedItem();
                Clube v = (Clube) comboVisitante.getSelectedItem();

                Partida nova = controller.criarPartida(camp, m, v, txtDataHora.getText());

                comboPartidasApostas.addItem(nova);
                comboPartidasAdmin.addItem(nova);

                JOptionPane.showMessageDialog(this, "Partida agendada!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(painelBase, BorderLayout.NORTH);
        return wrapper;
    }

    private JPanel criarPainelCadastroCampeonato() {
        JPanel painelBase = new JPanel(new BorderLayout());
        painelBase.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel painelForm = new JPanel(new GridLayout(3, 1, 10, 10));

        JLabel lblNome = new JLabel("Nome do Campeonato:");
        lblNome.setFont(fonteNormal);
        JTextField txtNomeCamp = new JTextField();
        estilizarInput(txtNomeCamp);

        JButton btnSalvar = new JButton("Criar Campeonato");
        estilizarBotao(btnSalvar);

        painelForm.add(lblNome);
        painelForm.add(txtNomeCamp);
        painelForm.add(btnSalvar);

        painelBase.add(criarTitulo("Cadastro de Campeonato"), BorderLayout.NORTH);
        painelBase.add(painelForm, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(painelBase, BorderLayout.NORTH);

        btnSalvar.addActionListener(e -> {
            try {
                Campeonato novoCamp = controller.criarCampeonato(txtNomeCamp.getText());
                comboCampeonatosCadastroClube.addItem(novoCamp);
                comboCampeonatosPartida.addItem(novoCamp);

                JOptionPane.showMessageDialog(this, "Campeonato '" + novoCamp.getNome() + "' criado!");
                txtNomeCamp.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        return wrapper;
    }

    private JPanel criarPainelCadastroClube() {
        JPanel painelBase = new JPanel(new BorderLayout());
        painelBase.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel painelForm = new JPanel(new GridLayout(5, 1, 5, 5));

        JLabel lblNome = new JLabel("Selecione o Clube:");
        lblNome.setFont(fonteNormal);

        JLabel lblCamp = new JLabel("Vincular ao Campeonato:");
        lblCamp.setFont(fonteNormal);

        JButton btnSalvar = new JButton("Adicionar Clube ao Campeonato");
        estilizarBotao(btnSalvar);

        painelForm.add(lblNome);
        painelForm.add(comboClubesGlobais);
        painelForm.add(lblCamp);
        painelForm.add(comboCampeonatosCadastroClube);
        painelForm.add(btnSalvar);

        painelBase.add(criarTitulo("Vincular Clubes (Máx: 8 por Camp)"), BorderLayout.NORTH);
        painelBase.add(painelForm, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(painelBase, BorderLayout.NORTH);

        btnSalvar.addActionListener(e -> {
            try {
                Clube clubeSelecionado = (Clube) comboClubesGlobais.getSelectedItem();
                Campeonato camp = (Campeonato) comboCampeonatosCadastroClube.getSelectedItem();

                controller.vincularClubeAoCampeonato(clubeSelecionado, camp);
                JOptionPane.showMessageDialog(this, "Clube " + clubeSelecionado.getNome() + " adicionado ao campeonato " + camp.getNome() + "!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        return wrapper;
    }

    private void estilizarInput(JTextField campo) {
        campo.setFont(fonteNormal);
        campo.setPreferredSize(new Dimension(200, 30));
    }

    private void estilizarCombo(JComboBox<?> combo) {
        combo.setFont(fonteNormal);
        combo.setPreferredSize(new Dimension(200, 30));
    }

    private void estilizarBotao(JButton botao) {
        botao.setFont(new Font("Segoe UI", Font.BOLD, 14));
        botao.setBackground(new Color(41, 128, 185));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JLabel criarTitulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(fonteTitulo);
        label.setForeground(new Color(44, 62, 80));
        label.setBorder(new EmptyBorder(0, 0, 15, 0));
        return label;
    }

    private JPanel criarPainelCadastroGrupo() {
        JPanel painelBase = new JPanel(new BorderLayout());
        painelBase.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel painelForm = new JPanel(new GridLayout(3, 1, 10, 10));

        JLabel lblNome = new JLabel("Nome do Grupo (Máximo 5 no sistema):");
        lblNome.setFont(fonteNormal);
        JTextField txtNomeGrupo = new JTextField();
        estilizarInput(txtNomeGrupo);

        JButton btnSalvar = new JButton("Criar Novo Grupo");
        estilizarBotao(btnSalvar);

        painelForm.add(lblNome);
        painelForm.add(txtNomeGrupo);
        painelForm.add(btnSalvar);

        painelBase.add(criarTitulo("Cadastro de Grupos de Aposta"), BorderLayout.NORTH);
        painelBase.add(painelForm, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(painelBase, BorderLayout.NORTH);

        btnSalvar.addActionListener(e -> {
            try {
                Grupo novoGrupo = controller.criarGrupo(txtNomeGrupo.getText());
                comboGruposCadastroParticipante.addItem(novoGrupo);
                comboGruposClassificacao.addItem(novoGrupo);
                JOptionPane.showMessageDialog(this, "Grupo criado com sucesso!");
                txtNomeGrupo.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        return wrapper;
    }

    private JPanel criarPainelCadastroParticipante() {
        JPanel painelBase = new JPanel(new BorderLayout());
        painelBase.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel painelForm = new JPanel(new GridLayout(5, 1, 5, 5));

        JLabel lblNome = new JLabel("Nome do Participante:");
        lblNome.setFont(fonteNormal);
        JTextField txtNomeParticipante = new JTextField();
        estilizarInput(txtNomeParticipante);

        JLabel lblGrupo = new JLabel("Vincular ao Grupo:");
        lblGrupo.setFont(fonteNormal);

        JButton btnSalvar = new JButton("Cadastrar Participante");
        estilizarBotao(btnSalvar);

        painelForm.add(lblNome);
        painelForm.add(txtNomeParticipante);
        painelForm.add(lblGrupo);
        painelForm.add(comboGruposCadastroParticipante);
        painelForm.add(btnSalvar);

        painelBase.add(criarTitulo("Adicionar Novo Participante"), BorderLayout.NORTH);
        painelBase.add(painelForm, BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(painelBase, BorderLayout.NORTH);

        btnSalvar.addActionListener(e -> {
            try {
                Grupo grupo = (Grupo) comboGruposCadastroParticipante.getSelectedItem();
                Participante novo = controller.cadastrarParticipanteNoGrupo(txtNomeParticipante.getText(), grupo);
                comboParticipantesApostas.addItem(novo);
                JOptionPane.showMessageDialog(this, "Participante cadastrado!");
                txtNomeParticipante.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        return wrapper;
    }

    private JPanel criarPainelApostas() {
        JPanel painelBase = new JPanel(new BorderLayout());
        painelBase.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel painelForm = new JPanel(new GridLayout(6, 2, 10, 15));

        JTextField txtGolsM = new JTextField();
        JTextField txtGolsV = new JTextField();
        estilizarInput(txtGolsM);
        estilizarInput(txtGolsV);

        JButton btnApostar = new JButton("Registrar Aposta");
        estilizarBotao(btnApostar);

        painelForm.add(new JLabel("Apostador:"));
        painelForm.add(comboParticipantesApostas);

        painelForm.add(new JLabel("Jogo:"));
        painelForm.add(comboPartidasApostas);

        painelForm.add(new JLabel("Placar Mandante:"));
        painelForm.add(txtGolsM);
        painelForm.add(new JLabel("Placar Visitante:"));
        painelForm.add(txtGolsV);
        painelForm.add(new JLabel());
        painelForm.add(btnApostar);

        painelBase.add(criarTitulo("Central de Palpites"), BorderLayout.NORTH);
        painelBase.add(painelForm, BorderLayout.CENTER);

        btnApostar.addActionListener(e -> {
            try {
                Partida p = (Partida) comboPartidasApostas.getSelectedItem();
                Participante part = (Participante) comboParticipantesApostas.getSelectedItem();
                controller.registrarAposta(part, p, Integer.parseInt(txtGolsM.getText()), Integer.parseInt(txtGolsV.getText()));
                JOptionPane.showMessageDialog(this, "Aposta registrada!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(painelBase, BorderLayout.NORTH);
        return wrapper;
    }

    private JPanel criarPainelResultados() {
        JPanel painelBase = new JPanel(new BorderLayout());
        painelBase.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel painelForm = new JPanel(new GridLayout(4, 2, 10, 15));
        JTextField txtGolsM = new JTextField();
        JTextField txtGolsV = new JTextField();
        estilizarInput(txtGolsM);
        estilizarInput(txtGolsV);

        JButton btnSalvar = new JButton("Finalizar Jogo e Calcular Pontos");
        estilizarBotao(btnSalvar);
        btnSalvar.setBackground(new Color(192, 57, 43));

        painelForm.add(new JLabel("Selecione a Partida:"));
        painelForm.add(comboPartidasAdmin);

        painelForm.add(new JLabel("Gols Mandante (Real):"));
        painelForm.add(txtGolsM);
        painelForm.add(new JLabel("Gols Visitante (Real):"));
        painelForm.add(txtGolsV);
        painelForm.add(new JLabel());
        painelForm.add(btnSalvar);

        painelBase.add(criarTitulo("Painel do Administrador"), BorderLayout.NORTH);
        painelBase.add(painelForm, BorderLayout.CENTER);

        btnSalvar.addActionListener(e -> {
            try {
                Partida p = (Partida) comboPartidasAdmin.getSelectedItem();
                if (p == null) throw new Exception("Selecione uma partida.");

                controller.atualizarResultado(p, Integer.parseInt(txtGolsM.getText()), Integer.parseInt(txtGolsV.getText()));
                JOptionPane.showMessageDialog(this, "Resultado salvo!");
                atualizarTabelaClassificacao();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(painelBase, BorderLayout.NORTH);
        return wrapper;
    }

    private JPanel criarPainelClassificacao() {
        JPanel painelBase = new JPanel(new BorderLayout(0, 15));
        painelBase.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelTopo.add(new JLabel("Filtrar por Grupo: "));
        painelTopo.add(comboGruposClassificacao);

        JButton btnAtualizar = new JButton("Carregar Tabela");
        estilizarBotao(btnAtualizar);
        painelTopo.add(btnAtualizar);

        tabelaClassificacao = new JTable();
        tabelaClassificacao.setFont(fonteNormal);
        tabelaClassificacao.setRowHeight(25);
        tabelaClassificacao.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        painelBase.add(painelTopo, BorderLayout.NORTH);
        painelBase.add(new JScrollPane(tabelaClassificacao), BorderLayout.CENTER);

        btnAtualizar.addActionListener(e -> atualizarTabelaClassificacao());

        return painelBase;
    }

    private void atualizarTabelaClassificacao() {
        Grupo grupoAtual = (Grupo) comboGruposClassificacao.getSelectedItem();
        String[] colunas = {"Posição", "Participante", "Papel", "Pontos"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);

        if (grupoAtual != null) {
            java.util.List<Participante> rank = new java.util.ArrayList<>(grupoAtual.getParticipantes());
            rank.sort(Comparator.comparingInt(Participante::getPontuacaoTotal).reversed());

            int posicao = 1;
            for (Participante p : rank) {
                model.addRow(new Object[]{posicao++, p.getNome(), p.exibirPapel(), p.getPontuacaoTotal()});
            }
        }
        tabelaClassificacao.setModel(model);
    }
}