// Generated from /home/gxbirux/Documents/dev/lapr4/shodrone.SP/src/main/antlr/PortugueseTemplate.g4 by ANTLR 4.13.2
package PortugueseTemplate;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class PortugueseTemplateParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, T__33=34, T__34=35, T__35=36, T__36=37, T__37=38, 
		T__38=39, T__39=40, T__40=41, NEWLINE=42, WS=43;
	public static final int
		RULE_template = 0, RULE_intro = 1, RULE_body = 2, RULE_farewell = 3, RULE_show_details = 4, 
		RULE_drones = 5, RULE_figures = 6, RULE_company = 7, RULE_address = 8, 
		RULE_vat = 9, RULE_ref = 10, RULE_proposal = 11, RULE_date = 12, RULE_url = 13, 
		RULE_price = 14, RULE_crm_name = 15, RULE_duration = 16, RULE_drone_model = 17, 
		RULE_units = 18, RULE_position = 19, RULE_description = 20, RULE_time = 21, 
		RULE_address2 = 22;
	private static String[] makeRuleNames() {
		return new String[] {
			"template", "intro", "body", "farewell", "show_details", "drones", "figures", 
			"company", "address", "vat", "ref", "proposal", "date", "url", "price", 
			"crm_name", "duration", "drone_model", "units", "position", "description", 
			"time", "address2"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'[page break]'", "'Exmos. Senhores'", "'A Shodrone tem o prazer de submeter \\u00E0 V/ aprecia\\u00E7\\u00E3o uma proposta para execu\\u00E7\\u00E3o de um show a\\u00E9reo com drones, conforme descri\\u00E7\\u00E3o abaixo.'", 
			"'A Shodrone \\u00E9 uma empresa que d\\u00E1 prioridade \\u00E0 seguran\\u00E7a, pelo que usa a mais avan\\u00E7ada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows s\\u00E3o pr\\u00E9via e cuidadosamente testados/simulados com a tecnologia AI-Test\\u00A9 antes de serem apresentados ao cliente. No link '", 
			"' encontra-se um v\\u00EDdeo com a simula\\u00E7\\u00E3o do show proposto.'", 
			"'Com a aplica\\u00E7\\u00E3o do AI-Test\\u00A9, um exclusivo da Shodrone, temos a confian\\u00E7a de oferecer um seguro de responsabilidade civil no valor de '", 
			"' para o show. Os dados detalhados do show s\\u00E3o apresentados em anexo.'", 
			"'Estando certos que seremos alvo da V/ prefer\\u00EAncia.'", "'Subscrevemo-nos ao dispor.'", 
			"'Melhores cumprimentos,'", "'CRM Manager'", "'Anexo \\u2013 Detalhes do Show '", 
			"'Local de realiza\\u00E7\\u00E3o \\u2013 '", "'Data \\u2013 '", "'Hora \\u2013 '", 
			"'Dura\\u00E7\\u00E3o \\u2013 '", "' minutos.'", "'#Lista de drones utilizados'", 
			"'\\u2013'", "'unidades.'", "'#Lista de figuras'", "'-'", "'[Company name]'", 
			"'[Address with postal code and country]'", "'[VAT Number]'", "'Refer\\u00EAncia '", 
			"' / '", "'Proposta de Show'", "'[proposal number]'", "'[show proposal number]'", 
			"'[date]'", "'[date of the event]'", "'[link to show simulation video]'", 
			"'[valor do seguro]'", "'[CRM Manager Name]'", "'[duration]'", "'[model]'", 
			"'[quantity]'", "'[position in show]'", "'[figure name]'", "'[GPS coordinates of the location]'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, "NEWLINE", "WS"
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
	public String getGrammarFileName() { return "PortugueseTemplate.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PortugueseTemplateParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContext extends ParserRuleContext {
		public IntroContext intro() {
			return getRuleContext(IntroContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseTemplateParser.NEWLINE, i);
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
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitTemplate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContext template() throws RecognitionException {
		TemplateContext _localctx = new TemplateContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_template);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(46);
			intro();
			setState(47);
			match(NEWLINE);
			setState(48);
			match(NEWLINE);
			setState(49);
			ref();
			setState(50);
			match(NEWLINE);
			setState(51);
			match(NEWLINE);
			setState(52);
			body();
			setState(53);
			match(NEWLINE);
			setState(54);
			match(NEWLINE);
			setState(55);
			farewell();
			setState(56);
			match(NEWLINE);
			setState(57);
			match(NEWLINE);
			setState(58);
			match(T__0);
			setState(59);
			match(NEWLINE);
			setState(60);
			match(NEWLINE);
			setState(61);
			show_details();
			setState(62);
			match(NEWLINE);
			setState(63);
			match(NEWLINE);
			setState(64);
			drones();
			setState(65);
			match(NEWLINE);
			setState(66);
			match(NEWLINE);
			setState(67);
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
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseTemplateParser.NEWLINE, i);
		}
		public CompanyContext company() {
			return getRuleContext(CompanyContext.class,0);
		}
		public AddressContext address() {
			return getRuleContext(AddressContext.class,0);
		}
		public VatContext vat() {
			return getRuleContext(VatContext.class,0);
		}
		public IntroContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_intro; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterIntro(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitIntro(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitIntro(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntroContext intro() throws RecognitionException {
		IntroContext _localctx = new IntroContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_intro);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(69);
			match(T__1);
			setState(70);
			match(NEWLINE);
			setState(71);
			company();
			setState(72);
			match(NEWLINE);
			setState(73);
			address();
			setState(74);
			match(NEWLINE);
			setState(75);
			vat();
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
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseTemplateParser.NEWLINE, i);
		}
		public UrlContext url() {
			return getRuleContext(UrlContext.class,0);
		}
		public PriceContext price() {
			return getRuleContext(PriceContext.class,0);
		}
		public BodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BodyContext body() throws RecognitionException {
		BodyContext _localctx = new BodyContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_body);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(77);
			match(T__2);
			setState(78);
			match(NEWLINE);
			setState(79);
			match(T__3);
			setState(80);
			url();
			setState(81);
			match(T__4);
			setState(82);
			match(NEWLINE);
			setState(83);
			match(NEWLINE);
			setState(84);
			match(T__5);
			setState(85);
			price();
			setState(86);
			match(T__6);
			setState(87);
			match(NEWLINE);
			setState(88);
			match(NEWLINE);
			setState(89);
			match(T__7);
			setState(90);
			match(NEWLINE);
			setState(91);
			match(NEWLINE);
			setState(92);
			match(T__8);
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
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseTemplateParser.NEWLINE, i);
		}
		public Crm_nameContext crm_name() {
			return getRuleContext(Crm_nameContext.class,0);
		}
		public FarewellContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_farewell; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterFarewell(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitFarewell(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitFarewell(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FarewellContext farewell() throws RecognitionException {
		FarewellContext _localctx = new FarewellContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_farewell);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(94);
			match(T__9);
			setState(95);
			match(NEWLINE);
			setState(96);
			match(NEWLINE);
			setState(97);
			crm_name();
			setState(98);
			match(NEWLINE);
			setState(99);
			match(T__10);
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
		public ProposalContext proposal() {
			return getRuleContext(ProposalContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(PortugueseTemplateParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(PortugueseTemplateParser.NEWLINE, i);
		}
		public Address2Context address2() {
			return getRuleContext(Address2Context.class,0);
		}
		public DateContext date() {
			return getRuleContext(DateContext.class,0);
		}
		public TimeContext time() {
			return getRuleContext(TimeContext.class,0);
		}
		public DurationContext duration() {
			return getRuleContext(DurationContext.class,0);
		}
		public Show_detailsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_show_details; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterShow_details(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitShow_details(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitShow_details(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Show_detailsContext show_details() throws RecognitionException {
		Show_detailsContext _localctx = new Show_detailsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_show_details);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(101);
			match(T__11);
			setState(102);
			proposal();
			setState(103);
			match(NEWLINE);
			setState(104);
			match(NEWLINE);
			setState(105);
			match(T__12);
			setState(106);
			address2();
			setState(107);
			match(NEWLINE);
			setState(108);
			match(T__13);
			setState(109);
			date();
			setState(110);
			match(NEWLINE);
			setState(111);
			match(T__14);
			setState(112);
			time();
			setState(113);
			match(NEWLINE);
			setState(114);
			match(T__15);
			setState(115);
			duration();
			setState(116);
			match(T__16);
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
		public TerminalNode NEWLINE() { return getToken(PortugueseTemplateParser.NEWLINE, 0); }
		public Drone_modelContext drone_model() {
			return getRuleContext(Drone_modelContext.class,0);
		}
		public UnitsContext units() {
			return getRuleContext(UnitsContext.class,0);
		}
		public DronesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_drones; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterDrones(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitDrones(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitDrones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DronesContext drones() throws RecognitionException {
		DronesContext _localctx = new DronesContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_drones);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(118);
			match(T__17);
			setState(119);
			match(NEWLINE);
			setState(120);
			drone_model();
			setState(121);
			match(T__18);
			setState(122);
			units();
			setState(123);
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
	public static class FiguresContext extends ParserRuleContext {
		public TerminalNode NEWLINE() { return getToken(PortugueseTemplateParser.NEWLINE, 0); }
		public PositionContext position() {
			return getRuleContext(PositionContext.class,0);
		}
		public DescriptionContext description() {
			return getRuleContext(DescriptionContext.class,0);
		}
		public FiguresContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figures; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterFigures(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitFigures(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitFigures(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FiguresContext figures() throws RecognitionException {
		FiguresContext _localctx = new FiguresContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_figures);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(125);
			match(T__20);
			setState(126);
			match(NEWLINE);
			setState(127);
			position();
			setState(128);
			_la = _input.LA(1);
			if ( !(_la==T__18 || _la==T__21) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(129);
			description();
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
	public static class CompanyContext extends ParserRuleContext {
		public CompanyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_company; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterCompany(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitCompany(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitCompany(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CompanyContext company() throws RecognitionException {
		CompanyContext _localctx = new CompanyContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_company);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(131);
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
	public static class AddressContext extends ParserRuleContext {
		public AddressContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_address; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterAddress(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitAddress(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitAddress(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AddressContext address() throws RecognitionException {
		AddressContext _localctx = new AddressContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_address);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(133);
			match(T__23);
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
	public static class VatContext extends ParserRuleContext {
		public VatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vat; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterVat(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitVat(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitVat(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VatContext vat() throws RecognitionException {
		VatContext _localctx = new VatContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_vat);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			match(T__24);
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
		public ProposalContext proposal() {
			return getRuleContext(ProposalContext.class,0);
		}
		public DateContext date() {
			return getRuleContext(DateContext.class,0);
		}
		public TerminalNode NEWLINE() { return getToken(PortugueseTemplateParser.NEWLINE, 0); }
		public RefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ref; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterRef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitRef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitRef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RefContext ref() throws RecognitionException {
		RefContext _localctx = new RefContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_ref);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(137);
			match(T__25);
			setState(138);
			proposal();
			setState(139);
			match(T__26);
			setState(140);
			date();
			setState(141);
			match(NEWLINE);
			setState(142);
			match(T__27);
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
	public static class ProposalContext extends ParserRuleContext {
		public ProposalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proposal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterProposal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitProposal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitProposal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProposalContext proposal() throws RecognitionException {
		ProposalContext _localctx = new ProposalContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_proposal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			_la = _input.LA(1);
			if ( !(_la==T__28 || _la==T__29) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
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
	public static class DateContext extends ParserRuleContext {
		public DateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_date; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterDate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitDate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitDate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DateContext date() throws RecognitionException {
		DateContext _localctx = new DateContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_date);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			_la = _input.LA(1);
			if ( !(_la==T__30 || _la==T__31) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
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
	public static class UrlContext extends ParserRuleContext {
		public UrlContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_url; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterUrl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitUrl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitUrl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UrlContext url() throws RecognitionException {
		UrlContext _localctx = new UrlContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_url);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(148);
			match(T__32);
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
	public static class PriceContext extends ParserRuleContext {
		public PriceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_price; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterPrice(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitPrice(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitPrice(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PriceContext price() throws RecognitionException {
		PriceContext _localctx = new PriceContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_price);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(150);
			match(T__33);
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
	public static class Crm_nameContext extends ParserRuleContext {
		public Crm_nameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_crm_name; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterCrm_name(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitCrm_name(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitCrm_name(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Crm_nameContext crm_name() throws RecognitionException {
		Crm_nameContext _localctx = new Crm_nameContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_crm_name);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			match(T__34);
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
	public static class DurationContext extends ParserRuleContext {
		public DurationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_duration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterDuration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitDuration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitDuration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DurationContext duration() throws RecognitionException {
		DurationContext _localctx = new DurationContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_duration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(154);
			match(T__35);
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
	public static class Drone_modelContext extends ParserRuleContext {
		public Drone_modelContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_drone_model; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterDrone_model(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitDrone_model(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitDrone_model(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Drone_modelContext drone_model() throws RecognitionException {
		Drone_modelContext _localctx = new Drone_modelContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_drone_model);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(156);
			match(T__36);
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
	public static class UnitsContext extends ParserRuleContext {
		public UnitsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_units; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterUnits(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitUnits(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitUnits(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnitsContext units() throws RecognitionException {
		UnitsContext _localctx = new UnitsContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_units);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(158);
			match(T__37);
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
	public static class PositionContext extends ParserRuleContext {
		public PositionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_position; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterPosition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitPosition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitPosition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PositionContext position() throws RecognitionException {
		PositionContext _localctx = new PositionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_position);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(160);
			match(T__38);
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
	public static class DescriptionContext extends ParserRuleContext {
		public DescriptionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_description; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterDescription(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitDescription(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitDescription(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DescriptionContext description() throws RecognitionException {
		DescriptionContext _localctx = new DescriptionContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_description);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(162);
			match(T__39);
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
	public static class TimeContext extends ParserRuleContext {
		public TimeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_time; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterTime(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitTime(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitTime(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TimeContext time() throws RecognitionException {
		TimeContext _localctx = new TimeContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_time);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(164);
			match(T__31);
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
	public static class Address2Context extends ParserRuleContext {
		public Address2Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_address2; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).enterAddress2(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PortugueseTemplateListener ) ((PortugueseTemplateListener)listener).exitAddress2(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PortugueseTemplateVisitor ) return ((PortugueseTemplateVisitor<? extends T>)visitor).visitAddress2(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Address2Context address2() throws RecognitionException {
		Address2Context _localctx = new Address2Context(_ctx, getState());
		enterRule(_localctx, 44, RULE_address2);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(166);
			match(T__40);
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
		"\u0004\u0001+\u00a9\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001"+
		"\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0011"+
		"\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0014"+
		"\u0001\u0014\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0000\u0000\u0017\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014"+
		"\u0016\u0018\u001a\u001c\u001e \"$&(*,\u0000\u0003\u0002\u0000\u0013\u0013"+
		"\u0016\u0016\u0001\u0000\u001d\u001e\u0001\u0000\u001f \u0091\u0000.\u0001"+
		"\u0000\u0000\u0000\u0002E\u0001\u0000\u0000\u0000\u0004M\u0001\u0000\u0000"+
		"\u0000\u0006^\u0001\u0000\u0000\u0000\be\u0001\u0000\u0000\u0000\nv\u0001"+
		"\u0000\u0000\u0000\f}\u0001\u0000\u0000\u0000\u000e\u0083\u0001\u0000"+
		"\u0000\u0000\u0010\u0085\u0001\u0000\u0000\u0000\u0012\u0087\u0001\u0000"+
		"\u0000\u0000\u0014\u0089\u0001\u0000\u0000\u0000\u0016\u0090\u0001\u0000"+
		"\u0000\u0000\u0018\u0092\u0001\u0000\u0000\u0000\u001a\u0094\u0001\u0000"+
		"\u0000\u0000\u001c\u0096\u0001\u0000\u0000\u0000\u001e\u0098\u0001\u0000"+
		"\u0000\u0000 \u009a\u0001\u0000\u0000\u0000\"\u009c\u0001\u0000\u0000"+
		"\u0000$\u009e\u0001\u0000\u0000\u0000&\u00a0\u0001\u0000\u0000\u0000("+
		"\u00a2\u0001\u0000\u0000\u0000*\u00a4\u0001\u0000\u0000\u0000,\u00a6\u0001"+
		"\u0000\u0000\u0000./\u0003\u0002\u0001\u0000/0\u0005*\u0000\u000001\u0005"+
		"*\u0000\u000012\u0003\u0014\n\u000023\u0005*\u0000\u000034\u0005*\u0000"+
		"\u000045\u0003\u0004\u0002\u000056\u0005*\u0000\u000067\u0005*\u0000\u0000"+
		"78\u0003\u0006\u0003\u000089\u0005*\u0000\u00009:\u0005*\u0000\u0000:"+
		";\u0005\u0001\u0000\u0000;<\u0005*\u0000\u0000<=\u0005*\u0000\u0000=>"+
		"\u0003\b\u0004\u0000>?\u0005*\u0000\u0000?@\u0005*\u0000\u0000@A\u0003"+
		"\n\u0005\u0000AB\u0005*\u0000\u0000BC\u0005*\u0000\u0000CD\u0003\f\u0006"+
		"\u0000D\u0001\u0001\u0000\u0000\u0000EF\u0005\u0002\u0000\u0000FG\u0005"+
		"*\u0000\u0000GH\u0003\u000e\u0007\u0000HI\u0005*\u0000\u0000IJ\u0003\u0010"+
		"\b\u0000JK\u0005*\u0000\u0000KL\u0003\u0012\t\u0000L\u0003\u0001\u0000"+
		"\u0000\u0000MN\u0005\u0003\u0000\u0000NO\u0005*\u0000\u0000OP\u0005\u0004"+
		"\u0000\u0000PQ\u0003\u001a\r\u0000QR\u0005\u0005\u0000\u0000RS\u0005*"+
		"\u0000\u0000ST\u0005*\u0000\u0000TU\u0005\u0006\u0000\u0000UV\u0003\u001c"+
		"\u000e\u0000VW\u0005\u0007\u0000\u0000WX\u0005*\u0000\u0000XY\u0005*\u0000"+
		"\u0000YZ\u0005\b\u0000\u0000Z[\u0005*\u0000\u0000[\\\u0005*\u0000\u0000"+
		"\\]\u0005\t\u0000\u0000]\u0005\u0001\u0000\u0000\u0000^_\u0005\n\u0000"+
		"\u0000_`\u0005*\u0000\u0000`a\u0005*\u0000\u0000ab\u0003\u001e\u000f\u0000"+
		"bc\u0005*\u0000\u0000cd\u0005\u000b\u0000\u0000d\u0007\u0001\u0000\u0000"+
		"\u0000ef\u0005\f\u0000\u0000fg\u0003\u0016\u000b\u0000gh\u0005*\u0000"+
		"\u0000hi\u0005*\u0000\u0000ij\u0005\r\u0000\u0000jk\u0003,\u0016\u0000"+
		"kl\u0005*\u0000\u0000lm\u0005\u000e\u0000\u0000mn\u0003\u0018\f\u0000"+
		"no\u0005*\u0000\u0000op\u0005\u000f\u0000\u0000pq\u0003*\u0015\u0000q"+
		"r\u0005*\u0000\u0000rs\u0005\u0010\u0000\u0000st\u0003 \u0010\u0000tu"+
		"\u0005\u0011\u0000\u0000u\t\u0001\u0000\u0000\u0000vw\u0005\u0012\u0000"+
		"\u0000wx\u0005*\u0000\u0000xy\u0003\"\u0011\u0000yz\u0005\u0013\u0000"+
		"\u0000z{\u0003$\u0012\u0000{|\u0005\u0014\u0000\u0000|\u000b\u0001\u0000"+
		"\u0000\u0000}~\u0005\u0015\u0000\u0000~\u007f\u0005*\u0000\u0000\u007f"+
		"\u0080\u0003&\u0013\u0000\u0080\u0081\u0007\u0000\u0000\u0000\u0081\u0082"+
		"\u0003(\u0014\u0000\u0082\r\u0001\u0000\u0000\u0000\u0083\u0084\u0005"+
		"\u0017\u0000\u0000\u0084\u000f\u0001\u0000\u0000\u0000\u0085\u0086\u0005"+
		"\u0018\u0000\u0000\u0086\u0011\u0001\u0000\u0000\u0000\u0087\u0088\u0005"+
		"\u0019\u0000\u0000\u0088\u0013\u0001\u0000\u0000\u0000\u0089\u008a\u0005"+
		"\u001a\u0000\u0000\u008a\u008b\u0003\u0016\u000b\u0000\u008b\u008c\u0005"+
		"\u001b\u0000\u0000\u008c\u008d\u0003\u0018\f\u0000\u008d\u008e\u0005*"+
		"\u0000\u0000\u008e\u008f\u0005\u001c\u0000\u0000\u008f\u0015\u0001\u0000"+
		"\u0000\u0000\u0090\u0091\u0007\u0001\u0000\u0000\u0091\u0017\u0001\u0000"+
		"\u0000\u0000\u0092\u0093\u0007\u0002\u0000\u0000\u0093\u0019\u0001\u0000"+
		"\u0000\u0000\u0094\u0095\u0005!\u0000\u0000\u0095\u001b\u0001\u0000\u0000"+
		"\u0000\u0096\u0097\u0005\"\u0000\u0000\u0097\u001d\u0001\u0000\u0000\u0000"+
		"\u0098\u0099\u0005#\u0000\u0000\u0099\u001f\u0001\u0000\u0000\u0000\u009a"+
		"\u009b\u0005$\u0000\u0000\u009b!\u0001\u0000\u0000\u0000\u009c\u009d\u0005"+
		"%\u0000\u0000\u009d#\u0001\u0000\u0000\u0000\u009e\u009f\u0005&\u0000"+
		"\u0000\u009f%\u0001\u0000\u0000\u0000\u00a0\u00a1\u0005\'\u0000\u0000"+
		"\u00a1\'\u0001\u0000\u0000\u0000\u00a2\u00a3\u0005(\u0000\u0000\u00a3"+
		")\u0001\u0000\u0000\u0000\u00a4\u00a5\u0005 \u0000\u0000\u00a5+\u0001"+
		"\u0000\u0000\u0000\u00a6\u00a7\u0005)\u0000\u0000\u00a7-\u0001\u0000\u0000"+
		"\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}