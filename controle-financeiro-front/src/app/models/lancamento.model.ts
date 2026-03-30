export interface Lancamento {
  id: number;
  descricao: string;
  valor: number;
  tipo: string;
  data: string;
  usuarioId: number;
  categoriaId: number;
  nomeCategoria?: string;
}