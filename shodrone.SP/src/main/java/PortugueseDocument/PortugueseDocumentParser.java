// Generated from /home/gxbirux/Documents/dev/lapr4/shodrone.SP/src/main/antlr/PortugueseDocument.g4 by ANTLR 4.13.2
package PortugueseDocument;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class PortugueseDocumentParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, NAME=26, ADDRESS=27, VAT=28, PROPOSAL_NUMBER=29, DRONE_MODEL=30, 
		FIGURE_CODE=31, DATE=32, TIME=33, NUMBER=34, URL=35, PRICE=36, NEWLINE=37, 
		WS=38;
	public static final int
		RULE_template = 0, RULE_intro = 1, RULE_ref = 2, RULE_body = 3, RULE_farewell = 4, 
		RULE_show_details = 5, RULE_drones = 6, RULE_drone = 7, RULE_figures = 8, 
		RULE_figure = 9;
	private static String[] makeRuleNames() {
		return new String[] {
			"template", "intro", "ref", "body", "farewell", "show_details", "drones", 
			"drone", "figures", "figure"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'[page break]'", "'Exmos. Senhores'", "'Refer\\u00EAncia'", "'/'", 
			"'Proposta de Show'", "'A Shodrone tem o prazer de submeter \\u00E0 V/ aprecia\\u00E7\\u00E3o uma proposta para execu\\u00E7\\u00E3o de um show a\\u00E9reo com drones, conforme descri\\u00E7\\u00E3o abaixo.'", 
			"'A Shodrone \\u00E9 uma empresa que d\\u00E1 prioridade \\u00E0 seguran\\u00E7a, pelo que usa a mais avan\\u00E7ada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows s\\u00E3o pr\\u00E9via e cuidadosamente testados/simulados com a tecnologia AI-Test\\u00A9 antes de serem apresentados ao cliente. No link '", 
			"' encontra-se um v\\u00EDdeo com a simula\\u00E7\\u00E3o do show proposto.'", 
			"'Com a aplica\\u00E7\\u00E3o do AI-Test\\u00A9, um exclusivo da Shodrone, temos a confian\\u00E7a de oferecer um seguro de responsabilidade civil no valor de '", 
			"' para o show. Os dados detalhados do show s\\u00E3o apresentados em anexo.'", 
			"'Estando certos que seremos alvo da V/ prefer\\u00EAncia.'", "'Subscrevemo-nos ao dispor.'", 
			"'Melhores cumprimentos,'", "'CRM Manager'", "'Anexo \\u2013 Detalhes do Show'", 
			"'Local de realiza\\u00E7\\u00E3o \\u2013 '", "'Data \\u2013 '", "'Hora \\u2013 '", 
			"'Dura\\u00E7\\u00E3o \\u2013 '", "'minutos.'", "'#Lista de drones utilizados'", 
			"'\\u2013'", "'unidades.'", "'#Lista de figuras'", "'-'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, "NAME", "ADDRESS", "VAT", "PROPOSAL_NUMBER", "DRONE_MODEL", 
			"FIGURE_CODE", "DATE", "TIME", "NUMBER", "URL", "PRICE", "NEWLINE", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "PortugueseDocument.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PortugueseDocumentParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContext extends ParserRuleContext {
		public IntroContext intro() {
			return getRuleContext(IntroContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseDocumentParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseDocumentParser.NEWLINE, i);
		}
		public RefContext ref() {
			return getRuleContext(RefContext.class,0);
		}
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public FarewellContext farewell() {
			return getRuleContext(FarewellContext.class,0);
		}
		public Show_detailsContext show_details() {
			return getRuleContext(Show_detailsContext.class,0);
		}
		public DronesContext drones() {
			return getRuleContext(DronesContext.class,0);
		}
		public FiguresContext figures() {
			return getRuleContext(FiguresContext.class,0);
		}
		public TemplateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_template; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitTemplate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContext template() throws RecognitionException {
		TemplateContext _localctx = new TemplateContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_template);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(20);
			intro();
			setState(21);
			match(NEWLINE);
			setState(22);
			match(NEWLINE);
			setState(23);
			ref();
			setState(24);
			match(NEWLINE);
			setState(25);
			match(NEWLINE);
			setState(26);
			body();
			setState(27);
			match(NEWLINE);
			setState(28);
			match(NEWLINE);
			setState(29);
			farewell();
			setState(30);
			match(NEWLINE);
			setState(31);
			match(NEWLINE);
			setState(32);
			match(T__0);
			setState(33);
			match(NEWLINE);
			setState(34);
			match(NEWLINE);
			setState(35);
			show_details();
			setState(36);
			match(NEWLINE);
			setState(37);
			match(NEWLINE);
			setState(38);
			drones();
			setState(39);
			match(NEWLINE);
			setState(40);
			match(NEWLINE);
			setState(41);
			figures();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IntroContext extends ParserRuleContext {
		public Token company_name;
		public Token address;
		public Token vat;
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseDocumentParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseDocumentParser.NEWLINE, i);
		}
		public TerminalNode NAME() { return getToken(PortugueseDocumentParser.NAME, 0); }
		public TerminalNode ADDRESS() { return getToken(PortugueseDocumentParser.ADDRESS, 0); }
		public TerminalNode VAT() { return getToken(PortugueseDocumentParser.VAT, 0); }
		public IntroContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_intro; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterIntro(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitIntro(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitIntro(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntroContext intro() throws RecognitionException {
		IntroContext _localctx = new IntroContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_intro);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(43);
			match(T__1);
			setState(44);
			match(NEWLINE);
			setState(45);
			((IntroContext)_localctx).company_name = match(NAME);
			setState(46);
			match(NEWLINE);
			setState(47);
			((IntroContext)_localctx).address = match(ADDRESS);
			setState(48);
			match(NEWLINE);
			setState(49);
			((IntroContext)_localctx).vat = match(VAT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RefContext extends ParserRuleContext {
		public Token proposal_number;
		public Token date;
		public TerminalNode NEWLINE() { return getToken(PortugueseDocumentParser.NEWLINE, 0); }
		public TerminalNode PROPOSAL_NUMBER() { return getToken(PortugueseDocumentParser.PROPOSAL_NUMBER, 0); }
		public TerminalNode DATE() { return getToken(PortugueseDocumentParser.DATE, 0); }
		public RefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ref; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterRef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitRef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitRef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RefContext ref() throws RecognitionException {
		RefContext _localctx = new RefContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_ref);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(51);
			match(T__2);
			setState(52);
			((RefContext)_localctx).proposal_number = match(PROPOSAL_NUMBER);
			setState(53);
			match(T__3);
			setState(54);
			((RefContext)_localctx).date = match(DATE);
			setState(55);
			match(NEWLINE);
			setState(56);
			match(T__4);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BodyContext extends ParserRuleContext {
		public Token url;
		public Token price;
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseDocumentParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseDocumentParser.NEWLINE, i);
		}
		public TerminalNode URL() { return getToken(PortugueseDocumentParser.URL, 0); }
		public TerminalNode PRICE() { return getToken(PortugueseDocumentParser.PRICE, 0); }
		public BodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BodyContext body() throws RecognitionException {
		BodyContext _localctx = new BodyContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_body);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			match(T__5);
			setState(59);
			match(NEWLINE);
			setState(60);
			match(T__6);
			setState(61);
			((BodyContext)_localctx).url = match(URL);
			setState(62);
			match(T__7);
			setState(63);
			match(NEWLINE);
			setState(64);
			match(NEWLINE);
			setState(65);
			match(T__8);
			setState(66);
			((BodyContext)_localctx).price = match(PRICE);
			setState(67);
			match(T__9);
			setState(68);
			match(NEWLINE);
			setState(69);
			match(NEWLINE);
			setState(70);
			match(T__10);
			setState(71);
			match(NEWLINE);
			setState(72);
			match(NEWLINE);
			setState(73);
			match(T__11);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FarewellContext extends ParserRuleContext {
		public Token crm_name;
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseDocumentParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseDocumentParser.NEWLINE, i);
		}
		public TerminalNode NAME() { return getToken(PortugueseDocumentParser.NAME, 0); }
		public FarewellContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_farewell; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterFarewell(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitFarewell(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitFarewell(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FarewellContext farewell() throws RecognitionException {
		FarewellContext _localctx = new FarewellContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_farewell);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			match(T__12);
			setState(76);
			match(NEWLINE);
			setState(77);
			match(NEWLINE);
			setState(78);
			((FarewellContext)_localctx).crm_name = match(NAME);
			setState(79);
			match(NEWLINE);
			setState(80);
			match(T__13);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Show_detailsContext extends ParserRuleContext {
		public Token proposal_number;
		public Token address;
		public Token date;
		public Token time;
		public Token duration;
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseDocumentParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseDocumentParser.NEWLINE, i);
		}
		public TerminalNode PROPOSAL_NUMBER() { return getToken(PortugueseDocumentParser.PROPOSAL_NUMBER, 0); }
		public TerminalNode ADDRESS() { return getToken(PortugueseDocumentParser.ADDRESS, 0); }
		public TerminalNode DATE() { return getToken(PortugueseDocumentParser.DATE, 0); }
		public TerminalNode TIME() { return getToken(PortugueseDocumentParser.TIME, 0); }
		public TerminalNode NUMBER() { return getToken(PortugueseDocumentParser.NUMBER, 0); }
		public Show_detailsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_show_details; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterShow_details(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitShow_details(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitShow_details(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Show_detailsContext show_details() throws RecognitionException {
		Show_detailsContext _localctx = new Show_detailsContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_show_details);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(82);
			match(T__14);
			setState(83);
			((Show_detailsContext)_localctx).proposal_number = match(PROPOSAL_NUMBER);
			setState(84);
			match(NEWLINE);
			setState(85);
			match(NEWLINE);
			setState(86);
			match(T__15);
			setState(87);
			((Show_detailsContext)_localctx).address = match(ADDRESS);
			setState(88);
			match(NEWLINE);
			setState(89);
			match(T__16);
			setState(90);
			((Show_detailsContext)_localctx).date = match(DATE);
			setState(91);
			match(NEWLINE);
			setState(92);
			match(T__17);
			setState(93);
			((Show_detailsContext)_localctx).time = match(TIME);
			setState(94);
			match(NEWLINE);
			setState(95);
			match(T__18);
			setState(96);
			((Show_detailsContext)_localctx).duration = match(NUMBER);
			setState(97);
			match(T__19);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DronesContext extends ParserRuleContext {
		public List<DroneContext> drone() {
			return getRuleContexts(DroneContext.class);
		}
		public DroneContext drone(int i) {
			return getRuleContext(DroneContext.class,i);
		}
		public DronesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_drones; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterDrones(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitDrones(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitDrones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DronesContext drones() throws RecognitionException {
		DronesContext _localctx = new DronesContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_drones);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(99);
			match(T__20);
			setState(101); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(100);
					drone();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(103); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DroneContext extends ParserRuleContext {
		public Token drone_model;
		public Token units;
		public TerminalNode NEWLINE() { return getToken(PortugueseDocumentParser.NEWLINE, 0); }
		public TerminalNode DRONE_MODEL() { return getToken(PortugueseDocumentParser.DRONE_MODEL, 0); }
		public TerminalNode NUMBER() { return getToken(PortugueseDocumentParser.NUMBER, 0); }
		public DroneContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_drone; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterDrone(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitDrone(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitDrone(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneContext drone() throws RecognitionException {
		DroneContext _localctx = new DroneContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_drone);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(105);
			match(NEWLINE);
			setState(106);
			((DroneContext)_localctx).drone_model = match(DRONE_MODEL);
			setState(107);
			match(T__21);
			setState(108);
			((DroneContext)_localctx).units = match(NUMBER);
			setState(109);
			match(T__22);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FiguresContext extends ParserRuleContext {
		public List<FigureContext> figure() {
			return getRuleContexts(FigureContext.class);
		}
		public FigureContext figure(int i) {
			return getRuleContext(FigureContext.class,i);
		}
		public FiguresContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figures; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterFigures(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitFigures(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitFigures(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FiguresContext figures() throws RecognitionException {
		FiguresContext _localctx = new FiguresContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_figures);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(111);
			match(T__23);
			setState(113); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(112);
				figure();
				}
				}
				setState(115); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==NEWLINE );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FigureContext extends ParserRuleContext {
		public Token figure_code;
		public Token description;
		public TerminalNode NEWLINE() { return getToken(PortugueseDocumentParser.NEWLINE, 0); }
		public TerminalNode FIGURE_CODE() { return getToken(PortugueseDocumentParser.FIGURE_CODE, 0); }
		public TerminalNode NAME() { return getToken(PortugueseDocumentParser.NAME, 0); }
		public FigureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figure; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).enterFigure(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseDocumentListener ) ((PortugueseDocumentListener)listener).exitFigure(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseDocumentVisitor ) return ((PortugueseDocumentVisitor<? extends T>)visitor).visitFigure(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureContext figure() throws RecognitionException {
		FigureContext _localctx = new FigureContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_figure);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			match(NEWLINE);
			setState(118);
			((FigureContext)_localctx).figure_code = match(FIGURE_CODE);
			setState(119);
			_la = _input.LA(1);
			if ( !(_la==T__21 || _la==T__24) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(120);
			((FigureContext)_localctx).description = match(NAME);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001&{\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002"+
		"\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005"+
		"\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007"+
		"\b\u0002\t\u0007\t\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0004\u0006f\b"+
		"\u0006\u000b\u0006\f\u0006g\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0004\br\b\b\u000b\b\f"+
		"\bs\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0000\u0000\n\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0000\u0001\u0002\u0000\u0016"+
		"\u0016\u0019\u0019r\u0000\u0014\u0001\u0000\u0000\u0000\u0002+\u0001\u0000"+
		"\u0000\u0000\u00043\u0001\u0000\u0000\u0000\u0006:\u0001\u0000\u0000\u0000"+
		"\bK\u0001\u0000\u0000\u0000\nR\u0001\u0000\u0000\u0000\fc\u0001\u0000"+
		"\u0000\u0000\u000ei\u0001\u0000\u0000\u0000\u0010o\u0001\u0000\u0000\u0000"+
		"\u0012u\u0001\u0000\u0000\u0000\u0014\u0015\u0003\u0002\u0001\u0000\u0015"+
		"\u0016\u0005%\u0000\u0000\u0016\u0017\u0005%\u0000\u0000\u0017\u0018\u0003"+
		"\u0004\u0002\u0000\u0018\u0019\u0005%\u0000\u0000\u0019\u001a\u0005%\u0000"+
		"\u0000\u001a\u001b\u0003\u0006\u0003\u0000\u001b\u001c\u0005%\u0000\u0000"+
		"\u001c\u001d\u0005%\u0000\u0000\u001d\u001e\u0003\b\u0004\u0000\u001e"+
		"\u001f\u0005%\u0000\u0000\u001f \u0005%\u0000\u0000 !\u0005\u0001\u0000"+
		"\u0000!\"\u0005%\u0000\u0000\"#\u0005%\u0000\u0000#$\u0003\n\u0005\u0000"+
		"$%\u0005%\u0000\u0000%&\u0005%\u0000\u0000&\'\u0003\f\u0006\u0000\'(\u0005"+
		"%\u0000\u0000()\u0005%\u0000\u0000)*\u0003\u0010\b\u0000*\u0001\u0001"+
		"\u0000\u0000\u0000+,\u0005\u0002\u0000\u0000,-\u0005%\u0000\u0000-.\u0005"+
		"\u001a\u0000\u0000./\u0005%\u0000\u0000/0\u0005\u001b\u0000\u000001\u0005"+
		"%\u0000\u000012\u0005\u001c\u0000\u00002\u0003\u0001\u0000\u0000\u0000"+
		"34\u0005\u0003\u0000\u000045\u0005\u001d\u0000\u000056\u0005\u0004\u0000"+
		"\u000067\u0005 \u0000\u000078\u0005%\u0000\u000089\u0005\u0005\u0000\u0000"+
		"9\u0005\u0001\u0000\u0000\u0000:;\u0005\u0006\u0000\u0000;<\u0005%\u0000"+
		"\u0000<=\u0005\u0007\u0000\u0000=>\u0005#\u0000\u0000>?\u0005\b\u0000"+
		"\u0000?@\u0005%\u0000\u0000@A\u0005%\u0000\u0000AB\u0005\t\u0000\u0000"+
		"BC\u0005$\u0000\u0000CD\u0005\n\u0000\u0000DE\u0005%\u0000\u0000EF\u0005"+
		"%\u0000\u0000FG\u0005\u000b\u0000\u0000GH\u0005%\u0000\u0000HI\u0005%"+
		"\u0000\u0000IJ\u0005\f\u0000\u0000J\u0007\u0001\u0000\u0000\u0000KL\u0005"+
		"\r\u0000\u0000LM\u0005%\u0000\u0000MN\u0005%\u0000\u0000NO\u0005\u001a"+
		"\u0000\u0000OP\u0005%\u0000\u0000PQ\u0005\u000e\u0000\u0000Q\t\u0001\u0000"+
		"\u0000\u0000RS\u0005\u000f\u0000\u0000ST\u0005\u001d\u0000\u0000TU\u0005"+
		"%\u0000\u0000UV\u0005%\u0000\u0000VW\u0005\u0010\u0000\u0000WX\u0005\u001b"+
		"\u0000\u0000XY\u0005%\u0000\u0000YZ\u0005\u0011\u0000\u0000Z[\u0005 \u0000"+
		"\u0000[\\\u0005%\u0000\u0000\\]\u0005\u0012\u0000\u0000]^\u0005!\u0000"+
		"\u0000^_\u0005%\u0000\u0000_`\u0005\u0013\u0000\u0000`a\u0005\"\u0000"+
		"\u0000ab\u0005\u0014\u0000\u0000b\u000b\u0001\u0000\u0000\u0000ce\u0005"+
		"\u0015\u0000\u0000df\u0003\u000e\u0007\u0000ed\u0001\u0000\u0000\u0000"+
		"fg\u0001\u0000\u0000\u0000ge\u0001\u0000\u0000\u0000gh\u0001\u0000\u0000"+
		"\u0000h\r\u0001\u0000\u0000\u0000ij\u0005%\u0000\u0000jk\u0005\u001e\u0000"+
		"\u0000kl\u0005\u0016\u0000\u0000lm\u0005\"\u0000\u0000mn\u0005\u0017\u0000"+
		"\u0000n\u000f\u0001\u0000\u0000\u0000oq\u0005\u0018\u0000\u0000pr\u0003"+
		"\u0012\t\u0000qp\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000\u0000sq\u0001"+
		"\u0000\u0000\u0000st\u0001\u0000\u0000\u0000t\u0011\u0001\u0000\u0000"+
		"\u0000uv\u0005%\u0000\u0000vw\u0005\u001f\u0000\u0000wx\u0007\u0000\u0000"+
		"\u0000xy\u0005\u001a\u0000\u0000y\u0013\u0001\u0000\u0000\u0000\u0002"+
		"gs";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}