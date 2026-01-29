# Portfolio web y backoffice con Spring y PostgreSQL

Estos son los pasos para iniciar el porfolio web.

1. Iniciar la base de datos. La mejor forma es haciéndolo con Docker Compose. La configuración usada para este proyecto es la siguiente:

~~~yaml
services:
  db:
    image: postgres:15
    restart: no
    environment:
      POSTGRES_PASSWORD: <your-password>
    ports:
      - 5432:5432
    volumes:
      - <your-volume>:/var/lib/postgresql

volumes:
  <your-volume>:
~~~

> [!IMPORTANT]
> Si la base de datos no contiene las tablas requeridas, dará un fallo. Para crear las tablas, este es el esquema:

~~~sql
--
-- Name: estudios; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.estudios (
    id bigint NOT NULL,
    title character varying,
    institution character varying,
    description text,
    start_date date,
    end_date date
);


ALTER TABLE public.estudios OWNER TO postgres;

--
-- Name: estudios_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.estudios ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.estudios_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: experiencias; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.experiencias (
    id bigint NOT NULL,
    puesto character varying,
    empresa character varying,
    description text,
    start_date date,
    end_date date
);


ALTER TABLE public.experiencias OWNER TO postgres;

--
-- Name: experiencias_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.experiencias ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.experiencias_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: info; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.info (
    id bigint NOT NULL,
    name character varying,
    description text,
    photourl character varying,
    email character varying,
    linkedinurl character varying,
    githuburl character varying
);


ALTER TABLE public.info OWNER TO postgres;

--
-- Name: info_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.info ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.info_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: lenguajes; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.lenguajes (
    id bigint NOT NULL,
    name character varying,
    iconurl character varying
);


ALTER TABLE public.lenguajes OWNER TO postgres;

--
-- Name: lenguajes_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.lenguajes ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.lenguajes_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: proyecto_lenguaje; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.proyecto_lenguaje (
    id_proyecto bigint NOT NULL,
    id_lenguaje bigint NOT NULL
);


ALTER TABLE public.proyecto_lenguaje OWNER TO postgres;

--
-- Name: proyectos; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.proyectos (
    id bigint NOT NULL,
    name character varying,
    description text,
    githuburl character varying,
    imageurl character varying,
    date date
);


ALTER TABLE public.proyectos OWNER TO postgres;

--
-- Name: proyectos_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.proyectos ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.proyectos_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: usuarios; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.usuarios (
    id bigint NOT NULL,
    username character varying(50) NOT NULL,
    password character varying NOT NULL,
    email character varying(50) NOT NULL,
    role character varying(20) NOT NULL,
    enabled boolean NOT NULL
);


ALTER TABLE public.usuarios OWNER TO postgres;

--
-- Name: usuarios_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

ALTER TABLE public.usuarios ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY (
    SEQUENCE NAME public.usuarios_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- Name: estudios estudios_pk; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.estudios
    ADD CONSTRAINT estudios_pk PRIMARY KEY (id);


--
-- Name: experiencias experiencias_pk; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.experiencias
    ADD CONSTRAINT experiencias_pk PRIMARY KEY (id);


--
-- Name: info info_pk; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.info
    ADD CONSTRAINT info_pk PRIMARY KEY (id);


--
-- Name: lenguajes lenguajes_pk; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.lenguajes
    ADD CONSTRAINT lenguajes_pk PRIMARY KEY (id);


--
-- Name: proyecto_lenguaje proyecto_lenguaje_pk; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.proyecto_lenguaje
    ADD CONSTRAINT proyecto_lenguaje_pk PRIMARY KEY (id_proyecto, id_lenguaje);


--
-- Name: proyectos proyectos_pk; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.proyectos
    ADD CONSTRAINT proyectos_pk PRIMARY KEY (id);


--
-- Name: usuarios usuarios_pk; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuarios
    ADD CONSTRAINT usuarios_pk PRIMARY KEY (id);


--
-- Name: usuarios usuarios_unique; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuarios
    ADD CONSTRAINT usuarios_unique UNIQUE (username);


--
-- Name: usuarios usuarios_unique_1; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuarios
    ADD CONSTRAINT usuarios_unique_1 UNIQUE (email);


--
-- Name: proyecto_lenguaje proyecto_lenguaje_lenguajes_fk; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.proyecto_lenguaje
    ADD CONSTRAINT proyecto_lenguaje_lenguajes_fk FOREIGN KEY (id_lenguaje) REFERENCES public.lenguajes(id);


--
-- Name: proyecto_lenguaje proyecto_lenguaje_proyectos_fk; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.proyecto_lenguaje
    ADD CONSTRAINT proyecto_lenguaje_proyectos_fk FOREIGN KEY (id_proyecto) REFERENCES public.proyectos(id);


--
-- PostgreSQL database dump complete
--
~~~

2. Iniciar Spring. Podemos hacerlo con el siguiente comando:

~~~
mvn spring-boot:run
~~~

3. Entrar en el portfolio, entrando en un navegador.

Los usuarios por defecto que se registren serán administradores, por lo que podrán entrar en el panel de administración.
