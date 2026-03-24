create table tb_cliente (
    id bigint,
    nome varchar(50) not null,
    cpf bigint not null,
    tel bigint not null,
    endereco varchar(50) not null,
    numero bigint not null,
    cidade varchar(50) not null,
    estado varchar(50) not null,
    sexo varchar(15) not null,
    constraint pk_id_cliente primary key(id),
    constraint ck_sexo_cliente check (sexo in ('Masculino', 'Feminino'))
);

create table tb_estoque(
    id bigint,
    codigo varchar(20) not null,
    nome varchar(50) not null,
    quantidade_disponivel int not null,
    constraint pk_id_estoque primary key(id)
);

create table tb_produto(
    id bigint,
    codigo varchar(10) not null,
    nome varchar(50) not null,
    descricao varchar(100) not null,
    valor numeric(10,2) not null,
    cor varchar(30) not null,
    id_estoque_fk bigint,
    constraint pk_id_produto primary key(id),
    constraint fk_id_estoque_produto foreign key(id_estoque_fk) references tb_estoque(id)
);

create table tb_venda(
    id bigint,
    codigo varchar(10) not null,
    id_cliente_fk bigint not null,
    valor_total numeric(10,2) not null,
    data_venda timestamptz not null,
    status_venda varchar(50) not null,
    constraint pk_id_venda primary key(id),
    constraint fk_id_cliente_venda foreign key(id_cliente_fk) references tb_cliente(id)
);

create table tb_produto_quantidade(
    id bigint,
    id_produto_fk bigint not null,
    id_venda_fk bigint not null,
    quantidade int not null,
    valor_total numeric(10,2) not null,
    constraint pk_id_prod_venda primary key(id),
    constraint fk_id_prod_venda foreign key(id_produto_fk) references tb_produto(id),
    constraint fk_id_prod_venda_venda foreign key(id_venda_fk) references tb_venda(id)
);

create sequence sq_cliente start 1 increment 1 owned by tb_cliente.id;
create sequence sq_estoque start 1 increment 1 owned by tb_estoque.id;
create sequence sq_produto start 1 increment 1 owned by tb_produto.id;
create sequence sq_venda start 1 increment 1 owned by tb_venda.id;
create sequence sq_produto_quantidade start 1 increment 1 owned by tb_produto_quantidade.id;

alter table tb_cliente add constraint uk_cpf_cliente unique (cpf);
alter table tb_estoque add constraint uk_codigo_estoque unique (codigo);
alter table tb_produto add constraint uk_codigo_produto unique (codigo);
alter table tb_venda add constraint uk_codigo_venda unique (codigo);

select v.id as id_venda, v.codigo, v.id_cliente_fk, v.valor_total, v.data_venda, v.status_venda,
       c.id as id_cliente, c.nome, c.cpf, c.tel, c.endereco, c.numero, c.cidade, c.estado, c.sexo,
       pq.id as id_prod_qtd, pq.quantidade, pq.valor_total as prod_qtd_valor_total
from tb_venda v
inner join tb_cliente c on v.id_cliente_fk = c.id
inner join tb_produto_quantidade pq on pq.id_venda_fk = v.id
where v.codigo = 'A1';

select pq.id, pq.quantidade, pq.valor_total,
       p.id as id_produto, p.codigo, p.nome, p.descricao, p.valor, p.cor, p.id_estoque_fk,
       e.id as id_estoque, e.codigo as estoque_codigo, e.nome as estoque_nome, e.quantidade_disponivel
from tb_produto_quantidade pq
inner join tb_produto p on p.id = pq.id_produto_fk
left join tb_estoque e on e.id = p.id_estoque_fk;
