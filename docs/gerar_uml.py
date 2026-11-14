"""Gera o diagrama UML (estilo ferramenta de desenho, fundo quadriculado)."""
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib.patches import Rectangle, FancyArrowPatch

LH, PAD, NAME_H = 0.52, 0.25, 0.75

def novo(W_UN, H_UN, w_in):
    global ax, fig
    fig, ax = plt.subplots(figsize=(w_in, w_in * H_UN / W_UN))
    ax.set_xlim(0, W_UN); ax.set_ylim(0, H_UN); ax.set_aspect("equal"); ax.axis("off")
    for i in range(W_UN + 1):
        ax.plot([i, i], [0, H_UN], color="#E3E3E3", lw=0.6, zorder=0)
    for j in range(H_UN + 1):
        ax.plot([0, W_UN], [j, j], color="#E3E3E3", lw=0.6, zorder=0)

def box(cx, top, w, name, stereo=None, attrs=(), methods=()):
    h_name = NAME_H * (2 if stereo else 1) + (0.15 if stereo else 0)
    h_attr = max(len(attrs), 1) * LH + PAD
    h_meth = max(len(methods), 1) * LH + PAD
    h = h_name + h_attr + h_meth
    x0, y0 = cx - w / 2, top - h
    ax.add_patch(Rectangle((x0, y0), w, h, fc="white", ec="black", lw=1.4, zorder=2))
    ax.plot([x0, x0 + w], [top - h_name] * 2, color="black", lw=1.2, zorder=3)
    ax.plot([x0, x0 + w], [top - h_name - h_attr] * 2, color="black", lw=1.2, zorder=3)
    ty = top - 0.45
    if stereo:
        ax.text(cx, ty, f"«{stereo}»", ha="center", va="center", fontsize=9, zorder=4)
        ty -= 0.65
    ax.text(cx, ty, name, ha="center", va="center", fontsize=11, fontweight="bold", zorder=4)
    for k, a in enumerate(attrs):
        ax.text(x0 + 0.25, top - h_name - PAD / 2 - LH * (k + .5), a, ha="left", va="center", fontsize=8.5, zorder=4)
    for k, m in enumerate(methods):
        ax.text(x0 + 0.25, top - h_name - h_attr - PAD / 2 - LH * (k + .5), m, ha="left", va="center", fontsize=8.5, zorder=4)
    return dict(cx=cx, cy=(top + y0) / 2, top=top, bottom=y0, left=x0, right=x0 + w)

def line(pts, dashed=False):
    xs, ys = zip(*pts)
    ax.plot(xs, ys, color="black", lw=1.3, zorder=1, linestyle=(0, (5, 4)) if dashed else "-")

def arrow(p0, p1, style, dashed=False):
    a = FancyArrowPatch(p0, p1, arrowstyle=style, mutation_scale=22 if "|" in style else 18, lw=1.3,
                        color="black", zorder=1, shrinkA=0, shrinkB=0,
                        linestyle=(0, (5, 4)) if dashed else "-")
    if "|" in style:
        a.set_facecolor("white")
    ax.add_patch(a)

def legenda(x, y, titulo, itens):
    ax.text(x, y, titulo, fontsize=9.5, fontweight="bold")
    for k, t in enumerate(itens):
        ax.text(x, y - 0.9 - k * 0.8, f"• {t}", fontsize=8.5)

def salvar(nome="diagrama-uml.png"):
    plt.savefig(nome, dpi=140, bbox_inches="tight", facecolor="white")
novo(80, 40, 26)
fac = box(42, 39, 36, "AberturaContaFacade", "Facade",
          ["- validadorCpf: ValidadorCpf", "- consultaRestricoes: ConsultaRestricoes", "- analiseRisco: AnaliseRisco",
           "- cadastro: CadastroClientes", "- gerador: GeradorNumeroConta", "- notificacao: ServicoNotificacao"],
          ["+ abrirConta(titular, cpf, idade, renda, tipo): Conta", "+ totalContas(): int", "+ getNotificacoes(): List<String>"])
cli = box(8, 39, 12, "Main", None, [], ["+ main(args)"])
subs = [
    (7,  "ValidadorCpf", [], ["+ validar(cpf): boolean"]),
    (20, "ConsultaRestricoes", ["- cpfsComRestricao: Set"], ["+ possuiRestricao(cpf): boolean"]),
    (33, "AnaliseRisco", [], ["+ aprovado(idade, renda, tipo): boolean"]),
    (46, "CadastroClientes", ["- contas: Map"], ["+ existe(cpf, tipo): boolean", "+ salvar(conta)", "+ total(): int"]),
    (59, "GeradorNumeroConta", ["- sequencia: int"], ["+ proximo(tipo): String"]),
    (72, "ServicoNotificacao", ["- enviadas: List"], ["+ enviarBoasVindas(conta): String", "+ getEnviadas(): List"]),
]
bx = {}
for cx, nome, a, m in subs:
    bx[nome] = box(cx, 24, 12.4, nome, None, a, m)
bus = 29.2
line([(fac["cx"], fac["bottom"]), (fac["cx"], bus)], True)
line([(7, bus), (72, bus)], True)
for cx, nome, a, m in subs:
    arrow((cx, bus), (cx, 24), "->", True)
conta = box(38, 14, 16, "Conta", None, ["- numero: String", "- titular: String", "- cpf: String", "- tipo: TipoConta"],
            ["+ getNumero(): String", "+ getTitular(): String", "+ getCpf(): String", "+ getTipo(): TipoConta"])
tipo = box(64, 14, 16, "TipoConta", "enumeration", ["CORRENTE", "POUPANCA", "- prefixo: String", "- rendaMinima: double"],
           ["+ getPrefixo(): String", "+ getRendaMinima(): double"])
# CadastroClientes -> Conta
cad = bx["CadastroClientes"]
arrow((44, cad["bottom"]), (44, 14), "->")
ax.text(44.4, 16.2, "0..*", fontsize=9)
# Conta -> TipoConta
arrow((conta["right"], 9.5), (tipo["left"], 9.5), "->")
ax.text(47.5, 10.1, "tipo 1", fontsize=9)
# Main -> Facade
arrow((cli["right"], 37.4), (fac["left"], 37.4), "->", True)
legenda(1, 11.5, "Legenda", ["AberturaContaFacade = Facade", "6 classes da fila do meio = subsistemas", "Dependência: tracejada com seta aberta",
                             "Falhas: AberturaContaException (RuntimeException)"])
salvar("diagrama-uml.png")
