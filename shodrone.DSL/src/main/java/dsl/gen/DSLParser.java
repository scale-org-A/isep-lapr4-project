package dsl.gen;// Generated from /home/defa0lt/sem4pi-2024-2025-sem4pi_2024_2025_g67/shodrone.DSL/src/main/antlr/DSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class DSLParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, T__33=34, T__34=35, T__35=36, INT=37, NEGINT=38, VALUEFORPI=39, 
		ONE_LETTER=40, ID_VARI=41, VERSION=42, FLOAT=43, ID_VARI_VELOCITYS=44, 
		COLOR=45, NEWLINE=46, SPACES=47;
	public static final int
		RULE_start = 0, RULE_versionDecl = 1, RULE_versionDrone = 2, RULE_droneType = 3, 
		RULE_pos = 4, RULE_expr_pos = 5, RULE_velocitys = 6, RULE_valueVelocity = 7, 
		RULE_distanceVariable = 8, RULE_distanceNameVariable = 9, RULE_figureDeclaration = 10, 
		RULE_figureName = 11, RULE_figureExpression = 12, RULE_figureExpressionDeclaration = 13, 
		RULE_exprFigureDeclaration = 14, RULE_beforeGroup = 15, RULE_codesBefore = 16, 
		RULE_codeExpressionBefore = 17, RULE_commandBefore = 18, RULE_beforePause = 19, 
		RULE_commandBeforePauseColors = 20, RULE_valuePi = 21, RULE_pause = 22, 
		RULE_afterPause = 23, RULE_commandAfterPauseColors = 24, RULE_afterGroup = 25, 
		RULE_codesAfter = 26, RULE_codeExpressionAfter = 27, RULE_commandAfter = 28;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "versionDecl", "versionDrone", "droneType", "pos", "expr_pos", 
			"velocitys", "valueVelocity", "distanceVariable", "distanceNameVariable", 
			"figureDeclaration", "figureName", "figureExpression", "figureExpressionDeclaration", 
			"exprFigureDeclaration", "beforeGroup", "codesBefore", "codeExpressionBefore", 
			"commandBefore", "beforePause", "commandBeforePauseColors", "valuePi", 
			"pause", "afterPause", "commandAfterPauseColors", "afterGroup", "codesAfter", 
			"codeExpressionAfter", "commandAfter"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DSL'", "'version'", "';'", "'DroneType'", "'droneType'", "'Position'", 
			"'='", "');'", "'('", "','", "'Velocity'", "'PI/'", "'Distance'", "'aLenght'", 
			"'aRadius'", "'Circle'", "'Rectangle'", "'Line'", "'Circumference'", 
			"'a'", "'+'", "'before'", "'endbefore'", "'group'", "'endgroup'", "'.lightsOn('", 
			"'.move('", "'),'", "'aVelocity);'", "'.rotate('", "',rotVelocity);'", 
			"'PI'", "'pause('", "'after'", "'endafter'", "'.lightsOff;'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, "INT", "NEGINT", "VALUEFORPI", "ONE_LETTER", "ID_VARI", "VERSION", 
			"FLOAT", "ID_VARI_VELOCITYS", "COLOR", "NEWLINE", "SPACES"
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
	public String getGrammarFileName() { return "DSL.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public DSLParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public VersionDeclContext versionDecl() {
			return getRuleContext(VersionDeclContext.class,0);
		}
		public VersionDroneContext versionDrone() {
			return getRuleContext(VersionDroneContext.class,0);
		}
		public DistanceVariableContext distanceVariable() {
			return getRuleContext(DistanceVariableContext.class,0);
		}
		public BeforeGroupContext beforeGroup() {
			return getRuleContext(BeforeGroupContext.class,0);
		}
		public BeforePauseContext beforePause() {
			return getRuleContext(BeforePauseContext.class,0);
		}
		public PauseContext pause() {
			return getRuleContext(PauseContext.class,0);
		}
		public AfterPauseContext afterPause() {
			return getRuleContext(AfterPauseContext.class,0);
		}
		public AfterGroupContext afterGroup() {
			return getRuleContext(AfterGroupContext.class,0);
		}
		public TerminalNode EOF() { return getToken(DSLParser.EOF, 0); }
		public List<PosContext> pos() {
			return getRuleContexts(PosContext.class);
		}
		public PosContext pos(int i) {
			return getRuleContext(PosContext.class,i);
		}
		public List<VelocitysContext> velocitys() {
			return getRuleContexts(VelocitysContext.class);
		}
		public VelocitysContext velocitys(int i) {
			return getRuleContext(VelocitysContext.class,i);
		}
		public List<FigureDeclarationContext> figureDeclaration() {
			return getRuleContexts(FigureDeclarationContext.class);
		}
		public FigureDeclarationContext figureDeclaration(int i) {
			return getRuleContext(FigureDeclarationContext.class,i);
		}
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitStart(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitStart(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			versionDecl();
			setState(59);
			versionDrone();
			setState(63);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__5) {
				{
				{
				setState(60);
				pos();
				}
				}
				setState(65);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(69);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__10) {
				{
				{
				setState(66);
				velocitys();
				}
				}
				setState(71);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(72);
			distanceVariable();
			setState(76);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 983040L) != 0)) {
				{
				{
				setState(73);
				figureDeclaration();
				}
				}
				setState(78);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(79);
			beforeGroup();
			setState(80);
			beforePause();
			setState(81);
			pause();
			setState(82);
			afterPause();
			setState(83);
			afterGroup();
			setState(84);
			match(EOF);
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
	public static class VersionDeclContext extends ParserRuleContext {
		public TerminalNode VERSION() { return getToken(DSLParser.VERSION, 0); }
		public VersionDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterVersionDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitVersionDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitVersionDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VersionDeclContext versionDecl() throws RecognitionException {
		VersionDeclContext _localctx = new VersionDeclContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_versionDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			match(T__0);
			setState(87);
			match(T__1);
			setState(88);
			match(VERSION);
			setState(89);
			match(T__2);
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
	public static class VersionDroneContext extends ParserRuleContext {
		public DroneTypeContext droneType() {
			return getRuleContext(DroneTypeContext.class,0);
		}
		public VersionDroneContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionDrone; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterVersionDrone(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitVersionDrone(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitVersionDrone(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VersionDroneContext versionDrone() throws RecognitionException {
		VersionDroneContext _localctx = new VersionDroneContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_versionDrone);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(91);
			match(T__3);
			setState(92);
			droneType();
			setState(93);
			match(T__2);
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
	public static class DroneTypeContext extends ParserRuleContext {
		public TerminalNode ONE_LETTER() { return getToken(DSLParser.ONE_LETTER, 0); }
		public DroneTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterDroneType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitDroneType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitDroneType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneTypeContext droneType() throws RecognitionException {
		DroneTypeContext _localctx = new DroneTypeContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_droneType);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(95);
			match(T__4);
			setState(96);
			match(ONE_LETTER);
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
	public static class PosContext extends ParserRuleContext {
		public TerminalNode ID_VARI() { return getToken(DSLParser.ID_VARI, 0); }
		public Expr_posContext expr_pos() {
			return getRuleContext(Expr_posContext.class,0);
		}
		public PosContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pos; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterPos(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitPos(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitPos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PosContext pos() throws RecognitionException {
		PosContext _localctx = new PosContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_pos);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(98);
			match(T__5);
			setState(99);
			match(ID_VARI);
			setState(100);
			match(T__6);
			setState(101);
			expr_pos();
			setState(102);
			match(T__7);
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
	public static class Expr_posContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(DSLParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(DSLParser.INT, i);
		}
		public Expr_posContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr_pos; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterExpr_pos(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitExpr_pos(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitExpr_pos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Expr_posContext expr_pos() throws RecognitionException {
		Expr_posContext _localctx = new Expr_posContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_expr_pos);
		try {
			setState(115);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__8:
				enterOuterAlt(_localctx, 1);
				{
				setState(104);
				match(T__8);
				setState(105);
				match(INT);
				setState(106);
				match(T__9);
				setState(107);
				match(INT);
				setState(108);
				match(T__9);
				setState(109);
				match(INT);
				}
				break;
			case INT:
				enterOuterAlt(_localctx, 2);
				{
				setState(110);
				match(INT);
				setState(111);
				match(T__9);
				setState(112);
				match(INT);
				setState(113);
				match(T__9);
				setState(114);
				match(INT);
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class VelocitysContext extends ParserRuleContext {
		public TerminalNode ID_VARI_VELOCITYS() { return getToken(DSLParser.ID_VARI_VELOCITYS, 0); }
		public ValueVelocityContext valueVelocity() {
			return getRuleContext(ValueVelocityContext.class,0);
		}
		public VelocitysContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_velocitys; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterVelocitys(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitVelocitys(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitVelocitys(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VelocitysContext velocitys() throws RecognitionException {
		VelocitysContext _localctx = new VelocitysContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_velocitys);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			match(T__10);
			setState(118);
			match(ID_VARI_VELOCITYS);
			setState(119);
			match(T__6);
			setState(120);
			valueVelocity();
			setState(121);
			match(T__2);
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
	public static class ValueVelocityContext extends ParserRuleContext {
		public TerminalNode FLOAT() { return getToken(DSLParser.FLOAT, 0); }
		public TerminalNode INT() { return getToken(DSLParser.INT, 0); }
		public ValueVelocityContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valueVelocity; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterValueVelocity(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitValueVelocity(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitValueVelocity(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueVelocityContext valueVelocity() throws RecognitionException {
		ValueVelocityContext _localctx = new ValueVelocityContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_valueVelocity);
		try {
			setState(127);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case FLOAT:
				enterOuterAlt(_localctx, 1);
				{
				setState(123);
				match(FLOAT);
				}
				break;
			case INT:
				enterOuterAlt(_localctx, 2);
				{
				setState(124);
				match(INT);
				}
				break;
			case T__11:
				enterOuterAlt(_localctx, 3);
				{
				setState(125);
				match(T__11);
				setState(126);
				match(INT);
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class DistanceVariableContext extends ParserRuleContext {
		public DistanceNameVariableContext distanceNameVariable() {
			return getRuleContext(DistanceNameVariableContext.class,0);
		}
		public TerminalNode INT() { return getToken(DSLParser.INT, 0); }
		public DistanceVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_distanceVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterDistanceVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitDistanceVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitDistanceVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DistanceVariableContext distanceVariable() throws RecognitionException {
		DistanceVariableContext _localctx = new DistanceVariableContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_distanceVariable);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(129);
			match(T__12);
			setState(130);
			distanceNameVariable();
			setState(131);
			match(T__6);
			setState(132);
			match(INT);
			setState(133);
			match(T__2);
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
	public static class DistanceNameVariableContext extends ParserRuleContext {
		public DistanceNameVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_distanceNameVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterDistanceNameVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitDistanceNameVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitDistanceNameVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DistanceNameVariableContext distanceNameVariable() throws RecognitionException {
		DistanceNameVariableContext _localctx = new DistanceNameVariableContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_distanceNameVariable);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			_la = _input.LA(1);
			if ( !(_la==T__13 || _la==T__14) ) {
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
	public static class FigureDeclarationContext extends ParserRuleContext {
		public FigureNameContext figureName() {
			return getRuleContext(FigureNameContext.class,0);
		}
		public FigureExpressionContext figureExpression() {
			return getRuleContext(FigureExpressionContext.class,0);
		}
		public FigureDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterFigureDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitFigureDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitFigureDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureDeclarationContext figureDeclaration() throws RecognitionException {
		FigureDeclarationContext _localctx = new FigureDeclarationContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_figureDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(137);
			figureName();
			setState(138);
			figureExpression();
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
	public static class FigureNameContext extends ParserRuleContext {
		public FigureNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterFigureName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitFigureName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitFigureName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureNameContext figureName() throws RecognitionException {
		FigureNameContext _localctx = new FigureNameContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_figureName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 983040L) != 0)) ) {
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
	public static class FigureExpressionContext extends ParserRuleContext {
		public FigureExpressionDeclarationContext figureExpressionDeclaration() {
			return getRuleContext(FigureExpressionDeclarationContext.class,0);
		}
		public ExprFigureDeclarationContext exprFigureDeclaration() {
			return getRuleContext(ExprFigureDeclarationContext.class,0);
		}
		public FigureExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterFigureExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitFigureExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitFigureExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureExpressionContext figureExpression() throws RecognitionException {
		FigureExpressionContext _localctx = new FigureExpressionContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_figureExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(142);
			figureExpressionDeclaration();
			setState(143);
			exprFigureDeclaration();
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
	public static class FigureExpressionDeclarationContext extends ParserRuleContext {
		public FigureNameContext figureName() {
			return getRuleContext(FigureNameContext.class,0);
		}
		public FigureExpressionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureExpressionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterFigureExpressionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitFigureExpressionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitFigureExpressionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureExpressionDeclarationContext figureExpressionDeclaration() throws RecognitionException {
		FigureExpressionDeclarationContext _localctx = new FigureExpressionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_figureExpressionDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(145);
			match(T__19);
			setState(146);
			figureName();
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
	public static class ExprFigureDeclarationContext extends ParserRuleContext {
		public TerminalNode ID_VARI() { return getToken(DSLParser.ID_VARI, 0); }
		public List<DistanceNameVariableContext> distanceNameVariable() {
			return getRuleContexts(DistanceNameVariableContext.class);
		}
		public DistanceNameVariableContext distanceNameVariable(int i) {
			return getRuleContext(DistanceNameVariableContext.class,i);
		}
		public DroneTypeContext droneType() {
			return getRuleContext(DroneTypeContext.class,0);
		}
		public TerminalNode INT() { return getToken(DSLParser.INT, 0); }
		public ExprFigureDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprFigureDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterExprFigureDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitExprFigureDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitExprFigureDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprFigureDeclarationContext exprFigureDeclaration() throws RecognitionException {
		ExprFigureDeclarationContext _localctx = new ExprFigureDeclarationContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_exprFigureDeclaration);
		try {
			setState(176);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(148);
				match(T__8);
				setState(149);
				match(ID_VARI);
				setState(150);
				match(T__9);
				setState(151);
				distanceNameVariable();
				setState(152);
				match(T__9);
				setState(153);
				droneType();
				setState(154);
				match(T__7);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(156);
				match(T__8);
				setState(157);
				match(ID_VARI);
				setState(158);
				match(T__9);
				setState(159);
				distanceNameVariable();
				setState(160);
				match(T__9);
				setState(161);
				distanceNameVariable();
				setState(162);
				match(T__9);
				setState(163);
				droneType();
				setState(164);
				match(T__7);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(166);
				match(T__8);
				setState(167);
				match(ID_VARI);
				setState(168);
				match(T__9);
				setState(169);
				distanceNameVariable();
				setState(170);
				match(T__20);
				setState(171);
				match(INT);
				setState(172);
				match(T__9);
				setState(173);
				droneType();
				setState(174);
				match(T__7);
				}
				break;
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
	public static class BeforeGroupContext extends ParserRuleContext {
		public List<CodesBeforeContext> codesBefore() {
			return getRuleContexts(CodesBeforeContext.class);
		}
		public CodesBeforeContext codesBefore(int i) {
			return getRuleContext(CodesBeforeContext.class,i);
		}
		public BeforeGroupContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_beforeGroup; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterBeforeGroup(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitBeforeGroup(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitBeforeGroup(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeforeGroupContext beforeGroup() throws RecognitionException {
		BeforeGroupContext _localctx = new BeforeGroupContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_beforeGroup);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(178);
			match(T__21);
			setState(182);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__19 || _la==T__23) {
				{
				{
				setState(179);
				codesBefore();
				}
				}
				setState(184);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(185);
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
	public static class CodesBeforeContext extends ParserRuleContext {
		public List<CodeExpressionBeforeContext> codeExpressionBefore() {
			return getRuleContexts(CodeExpressionBeforeContext.class);
		}
		public CodeExpressionBeforeContext codeExpressionBefore(int i) {
			return getRuleContext(CodeExpressionBeforeContext.class,i);
		}
		public CodesBeforeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_codesBefore; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterCodesBefore(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitCodesBefore(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitCodesBefore(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CodesBeforeContext codesBefore() throws RecognitionException {
		CodesBeforeContext _localctx = new CodesBeforeContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_codesBefore);
		int _la;
		try {
			setState(196);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__19:
				enterOuterAlt(_localctx, 1);
				{
				setState(187);
				codeExpressionBefore();
				}
				break;
			case T__23:
				enterOuterAlt(_localctx, 2);
				{
				setState(188);
				match(T__23);
				setState(192);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__19) {
					{
					{
					setState(189);
					codeExpressionBefore();
					}
					}
					setState(194);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(195);
				match(T__24);
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class CodeExpressionBeforeContext extends ParserRuleContext {
		public FigureExpressionDeclarationContext figureExpressionDeclaration() {
			return getRuleContext(FigureExpressionDeclarationContext.class,0);
		}
		public CommandBeforeContext commandBefore() {
			return getRuleContext(CommandBeforeContext.class,0);
		}
		public CodeExpressionBeforeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_codeExpressionBefore; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterCodeExpressionBefore(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitCodeExpressionBefore(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitCodeExpressionBefore(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CodeExpressionBeforeContext codeExpressionBefore() throws RecognitionException {
		CodeExpressionBeforeContext _localctx = new CodeExpressionBeforeContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_codeExpressionBefore);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(198);
			figureExpressionDeclaration();
			setState(199);
			commandBefore();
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
	public static class CommandBeforeContext extends ParserRuleContext {
		public TerminalNode COLOR() { return getToken(DSLParser.COLOR, 0); }
		public Expr_posContext expr_pos() {
			return getRuleContext(Expr_posContext.class,0);
		}
		public TerminalNode INT() { return getToken(DSLParser.INT, 0); }
		public CommandBeforeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commandBefore; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterCommandBefore(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitCommandBefore(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitCommandBefore(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommandBeforeContext commandBefore() throws RecognitionException {
		CommandBeforeContext _localctx = new CommandBeforeContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_commandBefore);
		try {
			setState(211);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__25:
				enterOuterAlt(_localctx, 1);
				{
				setState(201);
				match(T__25);
				setState(202);
				match(COLOR);
				setState(203);
				match(T__7);
				}
				break;
			case T__26:
				enterOuterAlt(_localctx, 2);
				{
				setState(204);
				match(T__26);
				setState(205);
				expr_pos();
				setState(206);
				match(T__27);
				setState(207);
				match(INT);
				setState(208);
				match(T__9);
				setState(209);
				match(T__28);
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class BeforePauseContext extends ParserRuleContext {
		public List<CommandBeforePauseColorsContext> commandBeforePauseColors() {
			return getRuleContexts(CommandBeforePauseColorsContext.class);
		}
		public CommandBeforePauseColorsContext commandBeforePauseColors(int i) {
			return getRuleContext(CommandBeforePauseColorsContext.class,i);
		}
		public BeforePauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_beforePause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterBeforePause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitBeforePause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitBeforePause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeforePauseContext beforePause() throws RecognitionException {
		BeforePauseContext _localctx = new BeforePauseContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_beforePause);
		int _la;
		try {
			setState(227);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__23:
				enterOuterAlt(_localctx, 1);
				{
				setState(213);
				match(T__23);
				setState(217);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__19) {
					{
					{
					setState(214);
					commandBeforePauseColors();
					}
					}
					setState(219);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(220);
				match(T__24);
				}
				break;
			case T__19:
			case T__32:
				enterOuterAlt(_localctx, 2);
				{
				setState(224);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__19) {
					{
					{
					setState(221);
					commandBeforePauseColors();
					}
					}
					setState(226);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class CommandBeforePauseColorsContext extends ParserRuleContext {
		public FigureExpressionDeclarationContext figureExpressionDeclaration() {
			return getRuleContext(FigureExpressionDeclarationContext.class,0);
		}
		public List<TerminalNode> ID_VARI() { return getTokens(DSLParser.ID_VARI); }
		public TerminalNode ID_VARI(int i) {
			return getToken(DSLParser.ID_VARI, i);
		}
		public ValuePiContext valuePi() {
			return getRuleContext(ValuePiContext.class,0);
		}
		public CommandBeforePauseColorsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commandBeforePauseColors; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterCommandBeforePauseColors(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitCommandBeforePauseColors(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitCommandBeforePauseColors(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommandBeforePauseColorsContext commandBeforePauseColors() throws RecognitionException {
		CommandBeforePauseColorsContext _localctx = new CommandBeforePauseColorsContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_commandBeforePauseColors);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(229);
			figureExpressionDeclaration();
			setState(230);
			match(T__29);
			setState(231);
			match(ID_VARI);
			setState(232);
			match(T__9);
			setState(233);
			match(ID_VARI);
			setState(234);
			match(T__9);
			setState(235);
			valuePi();
			setState(236);
			match(T__30);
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
	public static class ValuePiContext extends ParserRuleContext {
		public TerminalNode VALUEFORPI() { return getToken(DSLParser.VALUEFORPI, 0); }
		public ValuePiContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valuePi; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterValuePi(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitValuePi(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitValuePi(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValuePiContext valuePi() throws RecognitionException {
		ValuePiContext _localctx = new ValuePiContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_valuePi);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(238);
			_la = _input.LA(1);
			if ( !(_la==T__31 || _la==VALUEFORPI) ) {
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
	public static class PauseContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(DSLParser.INT, 0); }
		public PauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterPause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitPause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitPause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PauseContext pause() throws RecognitionException {
		PauseContext _localctx = new PauseContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_pause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(240);
			match(T__32);
			setState(241);
			match(INT);
			setState(242);
			match(T__7);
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
	public static class AfterPauseContext extends ParserRuleContext {
		public List<CommandAfterPauseColorsContext> commandAfterPauseColors() {
			return getRuleContexts(CommandAfterPauseColorsContext.class);
		}
		public CommandAfterPauseColorsContext commandAfterPauseColors(int i) {
			return getRuleContext(CommandAfterPauseColorsContext.class,i);
		}
		public AfterPauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_afterPause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterAfterPause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitAfterPause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitAfterPause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AfterPauseContext afterPause() throws RecognitionException {
		AfterPauseContext _localctx = new AfterPauseContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_afterPause);
		int _la;
		try {
			setState(258);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__19:
			case T__33:
				enterOuterAlt(_localctx, 1);
				{
				setState(247);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__19) {
					{
					{
					setState(244);
					commandAfterPauseColors();
					}
					}
					setState(249);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case T__23:
				enterOuterAlt(_localctx, 2);
				{
				setState(250);
				match(T__23);
				setState(254);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__19) {
					{
					{
					setState(251);
					commandAfterPauseColors();
					}
					}
					setState(256);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(257);
				match(T__24);
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class CommandAfterPauseColorsContext extends ParserRuleContext {
		public FigureExpressionDeclarationContext figureExpressionDeclaration() {
			return getRuleContext(FigureExpressionDeclarationContext.class,0);
		}
		public TerminalNode COLOR() { return getToken(DSLParser.COLOR, 0); }
		public CommandAfterPauseColorsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commandAfterPauseColors; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterCommandAfterPauseColors(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitCommandAfterPauseColors(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitCommandAfterPauseColors(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommandAfterPauseColorsContext commandAfterPauseColors() throws RecognitionException {
		CommandAfterPauseColorsContext _localctx = new CommandAfterPauseColorsContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_commandAfterPauseColors);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(260);
			figureExpressionDeclaration();
			setState(261);
			match(T__25);
			setState(262);
			match(COLOR);
			setState(263);
			match(T__7);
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
	public static class AfterGroupContext extends ParserRuleContext {
		public List<CodesAfterContext> codesAfter() {
			return getRuleContexts(CodesAfterContext.class);
		}
		public CodesAfterContext codesAfter(int i) {
			return getRuleContext(CodesAfterContext.class,i);
		}
		public AfterGroupContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_afterGroup; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterAfterGroup(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitAfterGroup(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitAfterGroup(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AfterGroupContext afterGroup() throws RecognitionException {
		AfterGroupContext _localctx = new AfterGroupContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_afterGroup);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(265);
			match(T__33);
			setState(269);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__19 || _la==T__23) {
				{
				{
				setState(266);
				codesAfter();
				}
				}
				setState(271);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(272);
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
	public static class CodesAfterContext extends ParserRuleContext {
		public List<CodeExpressionAfterContext> codeExpressionAfter() {
			return getRuleContexts(CodeExpressionAfterContext.class);
		}
		public CodeExpressionAfterContext codeExpressionAfter(int i) {
			return getRuleContext(CodeExpressionAfterContext.class,i);
		}
		public CodesAfterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_codesAfter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterCodesAfter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitCodesAfter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitCodesAfter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CodesAfterContext codesAfter() throws RecognitionException {
		CodesAfterContext _localctx = new CodesAfterContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_codesAfter);
		int _la;
		try {
			setState(283);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__19:
				enterOuterAlt(_localctx, 1);
				{
				setState(274);
				codeExpressionAfter();
				}
				break;
			case T__23:
				enterOuterAlt(_localctx, 2);
				{
				setState(275);
				match(T__23);
				setState(279);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__19) {
					{
					{
					setState(276);
					codeExpressionAfter();
					}
					}
					setState(281);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(282);
				match(T__24);
				}
				break;
			default:
				throw new NoViableAltException(this);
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
	public static class CodeExpressionAfterContext extends ParserRuleContext {
		public FigureExpressionDeclarationContext figureExpressionDeclaration() {
			return getRuleContext(FigureExpressionDeclarationContext.class,0);
		}
		public CommandAfterContext commandAfter() {
			return getRuleContext(CommandAfterContext.class,0);
		}
		public CodeExpressionAfterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_codeExpressionAfter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterCodeExpressionAfter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitCodeExpressionAfter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitCodeExpressionAfter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CodeExpressionAfterContext codeExpressionAfter() throws RecognitionException {
		CodeExpressionAfterContext _localctx = new CodeExpressionAfterContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_codeExpressionAfter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(285);
			figureExpressionDeclaration();
			setState(286);
			commandAfter();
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
	public static class CommandAfterContext extends ParserRuleContext {
		public Expr_posContext expr_pos() {
			return getRuleContext(Expr_posContext.class,0);
		}
		public TerminalNode INT() { return getToken(DSLParser.INT, 0); }
		public TerminalNode ID_VARI() { return getToken(DSLParser.ID_VARI, 0); }
		public CommandAfterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commandAfter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).enterCommandAfter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DSLListener) ((DSLListener)listener).exitCommandAfter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DSLVisitor) return ((DSLVisitor<? extends T>)visitor).visitCommandAfter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommandAfterContext commandAfter() throws RecognitionException {
		CommandAfterContext _localctx = new CommandAfterContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_commandAfter);
		try {
			setState(300);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(288);
				match(T__35);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(289);
				match(T__26);
				setState(290);
				expr_pos();
				setState(291);
				match(T__27);
				setState(292);
				match(INT);
				setState(293);
				match(T__9);
				setState(294);
				match(T__28);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(296);
				match(T__26);
				setState(297);
				match(ID_VARI);
				setState(298);
				match(T__9);
				setState(299);
				match(T__28);
				}
				break;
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
		"\u0004\u0001/\u012f\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000"+
		">\b\u0000\n\u0000\f\u0000A\t\u0000\u0001\u0000\u0005\u0000D\b\u0000\n"+
		"\u0000\f\u0000G\t\u0000\u0001\u0000\u0001\u0000\u0005\u0000K\b\u0000\n"+
		"\u0000\f\u0000N\t\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0003\u0005t\b\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0003\u0007\u0080\b\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001"+
		"\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00b1\b\u000e\u0001"+
		"\u000f\u0001\u000f\u0005\u000f\u00b5\b\u000f\n\u000f\f\u000f\u00b8\t\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010"+
		"\u00bf\b\u0010\n\u0010\f\u0010\u00c2\t\u0010\u0001\u0010\u0003\u0010\u00c5"+
		"\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0001\u0012\u0003\u0012\u00d4\b\u0012\u0001\u0013\u0001\u0013\u0005"+
		"\u0013\u00d8\b\u0013\n\u0013\f\u0013\u00db\t\u0013\u0001\u0013\u0001\u0013"+
		"\u0005\u0013\u00df\b\u0013\n\u0013\f\u0013\u00e2\t\u0013\u0003\u0013\u00e4"+
		"\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0005\u0017\u00f6"+
		"\b\u0017\n\u0017\f\u0017\u00f9\t\u0017\u0001\u0017\u0001\u0017\u0005\u0017"+
		"\u00fd\b\u0017\n\u0017\f\u0017\u0100\t\u0017\u0001\u0017\u0003\u0017\u0103"+
		"\b\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0019\u0001\u0019\u0005\u0019\u010c\b\u0019\n\u0019\f\u0019\u010f\t\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0005\u001a"+
		"\u0116\b\u001a\n\u001a\f\u001a\u0119\t\u001a\u0001\u001a\u0003\u001a\u011c"+
		"\b\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u012d\b\u001c\u0001"+
		"\u001c\u0000\u0000\u001d\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012"+
		"\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468\u0000\u0003\u0001\u0000"+
		"\u000e\u000f\u0001\u0000\u0010\u0013\u0002\u0000  \'\'\u0128\u0000:\u0001"+
		"\u0000\u0000\u0000\u0002V\u0001\u0000\u0000\u0000\u0004[\u0001\u0000\u0000"+
		"\u0000\u0006_\u0001\u0000\u0000\u0000\bb\u0001\u0000\u0000\u0000\ns\u0001"+
		"\u0000\u0000\u0000\fu\u0001\u0000\u0000\u0000\u000e\u007f\u0001\u0000"+
		"\u0000\u0000\u0010\u0081\u0001\u0000\u0000\u0000\u0012\u0087\u0001\u0000"+
		"\u0000\u0000\u0014\u0089\u0001\u0000\u0000\u0000\u0016\u008c\u0001\u0000"+
		"\u0000\u0000\u0018\u008e\u0001\u0000\u0000\u0000\u001a\u0091\u0001\u0000"+
		"\u0000\u0000\u001c\u00b0\u0001\u0000\u0000\u0000\u001e\u00b2\u0001\u0000"+
		"\u0000\u0000 \u00c4\u0001\u0000\u0000\u0000\"\u00c6\u0001\u0000\u0000"+
		"\u0000$\u00d3\u0001\u0000\u0000\u0000&\u00e3\u0001\u0000\u0000\u0000("+
		"\u00e5\u0001\u0000\u0000\u0000*\u00ee\u0001\u0000\u0000\u0000,\u00f0\u0001"+
		"\u0000\u0000\u0000.\u0102\u0001\u0000\u0000\u00000\u0104\u0001\u0000\u0000"+
		"\u00002\u0109\u0001\u0000\u0000\u00004\u011b\u0001\u0000\u0000\u00006"+
		"\u011d\u0001\u0000\u0000\u00008\u012c\u0001\u0000\u0000\u0000:;\u0003"+
		"\u0002\u0001\u0000;?\u0003\u0004\u0002\u0000<>\u0003\b\u0004\u0000=<\u0001"+
		"\u0000\u0000\u0000>A\u0001\u0000\u0000\u0000?=\u0001\u0000\u0000\u0000"+
		"?@\u0001\u0000\u0000\u0000@E\u0001\u0000\u0000\u0000A?\u0001\u0000\u0000"+
		"\u0000BD\u0003\f\u0006\u0000CB\u0001\u0000\u0000\u0000DG\u0001\u0000\u0000"+
		"\u0000EC\u0001\u0000\u0000\u0000EF\u0001\u0000\u0000\u0000FH\u0001\u0000"+
		"\u0000\u0000GE\u0001\u0000\u0000\u0000HL\u0003\u0010\b\u0000IK\u0003\u0014"+
		"\n\u0000JI\u0001\u0000\u0000\u0000KN\u0001\u0000\u0000\u0000LJ\u0001\u0000"+
		"\u0000\u0000LM\u0001\u0000\u0000\u0000MO\u0001\u0000\u0000\u0000NL\u0001"+
		"\u0000\u0000\u0000OP\u0003\u001e\u000f\u0000PQ\u0003&\u0013\u0000QR\u0003"+
		",\u0016\u0000RS\u0003.\u0017\u0000ST\u00032\u0019\u0000TU\u0005\u0000"+
		"\u0000\u0001U\u0001\u0001\u0000\u0000\u0000VW\u0005\u0001\u0000\u0000"+
		"WX\u0005\u0002\u0000\u0000XY\u0005*\u0000\u0000YZ\u0005\u0003\u0000\u0000"+
		"Z\u0003\u0001\u0000\u0000\u0000[\\\u0005\u0004\u0000\u0000\\]\u0003\u0006"+
		"\u0003\u0000]^\u0005\u0003\u0000\u0000^\u0005\u0001\u0000\u0000\u0000"+
		"_`\u0005\u0005\u0000\u0000`a\u0005(\u0000\u0000a\u0007\u0001\u0000\u0000"+
		"\u0000bc\u0005\u0006\u0000\u0000cd\u0005)\u0000\u0000de\u0005\u0007\u0000"+
		"\u0000ef\u0003\n\u0005\u0000fg\u0005\b\u0000\u0000g\t\u0001\u0000\u0000"+
		"\u0000hi\u0005\t\u0000\u0000ij\u0005%\u0000\u0000jk\u0005\n\u0000\u0000"+
		"kl\u0005%\u0000\u0000lm\u0005\n\u0000\u0000mt\u0005%\u0000\u0000no\u0005"+
		"%\u0000\u0000op\u0005\n\u0000\u0000pq\u0005%\u0000\u0000qr\u0005\n\u0000"+
		"\u0000rt\u0005%\u0000\u0000sh\u0001\u0000\u0000\u0000sn\u0001\u0000\u0000"+
		"\u0000t\u000b\u0001\u0000\u0000\u0000uv\u0005\u000b\u0000\u0000vw\u0005"+
		",\u0000\u0000wx\u0005\u0007\u0000\u0000xy\u0003\u000e\u0007\u0000yz\u0005"+
		"\u0003\u0000\u0000z\r\u0001\u0000\u0000\u0000{\u0080\u0005+\u0000\u0000"+
		"|\u0080\u0005%\u0000\u0000}~\u0005\f\u0000\u0000~\u0080\u0005%\u0000\u0000"+
		"\u007f{\u0001\u0000\u0000\u0000\u007f|\u0001\u0000\u0000\u0000\u007f}"+
		"\u0001\u0000\u0000\u0000\u0080\u000f\u0001\u0000\u0000\u0000\u0081\u0082"+
		"\u0005\r\u0000\u0000\u0082\u0083\u0003\u0012\t\u0000\u0083\u0084\u0005"+
		"\u0007\u0000\u0000\u0084\u0085\u0005%\u0000\u0000\u0085\u0086\u0005\u0003"+
		"\u0000\u0000\u0086\u0011\u0001\u0000\u0000\u0000\u0087\u0088\u0007\u0000"+
		"\u0000\u0000\u0088\u0013\u0001\u0000\u0000\u0000\u0089\u008a\u0003\u0016"+
		"\u000b\u0000\u008a\u008b\u0003\u0018\f\u0000\u008b\u0015\u0001\u0000\u0000"+
		"\u0000\u008c\u008d\u0007\u0001\u0000\u0000\u008d\u0017\u0001\u0000\u0000"+
		"\u0000\u008e\u008f\u0003\u001a\r\u0000\u008f\u0090\u0003\u001c\u000e\u0000"+
		"\u0090\u0019\u0001\u0000\u0000\u0000\u0091\u0092\u0005\u0014\u0000\u0000"+
		"\u0092\u0093\u0003\u0016\u000b\u0000\u0093\u001b\u0001\u0000\u0000\u0000"+
		"\u0094\u0095\u0005\t\u0000\u0000\u0095\u0096\u0005)\u0000\u0000\u0096"+
		"\u0097\u0005\n\u0000\u0000\u0097\u0098\u0003\u0012\t\u0000\u0098\u0099"+
		"\u0005\n\u0000\u0000\u0099\u009a\u0003\u0006\u0003\u0000\u009a\u009b\u0005"+
		"\b\u0000\u0000\u009b\u00b1\u0001\u0000\u0000\u0000\u009c\u009d\u0005\t"+
		"\u0000\u0000\u009d\u009e\u0005)\u0000\u0000\u009e\u009f\u0005\n\u0000"+
		"\u0000\u009f\u00a0\u0003\u0012\t\u0000\u00a0\u00a1\u0005\n\u0000\u0000"+
		"\u00a1\u00a2\u0003\u0012\t\u0000\u00a2\u00a3\u0005\n\u0000\u0000\u00a3"+
		"\u00a4\u0003\u0006\u0003\u0000\u00a4\u00a5\u0005\b\u0000\u0000\u00a5\u00b1"+
		"\u0001\u0000\u0000\u0000\u00a6\u00a7\u0005\t\u0000\u0000\u00a7\u00a8\u0005"+
		")\u0000\u0000\u00a8\u00a9\u0005\n\u0000\u0000\u00a9\u00aa\u0003\u0012"+
		"\t\u0000\u00aa\u00ab\u0005\u0015\u0000\u0000\u00ab\u00ac\u0005%\u0000"+
		"\u0000\u00ac\u00ad\u0005\n\u0000\u0000\u00ad\u00ae\u0003\u0006\u0003\u0000"+
		"\u00ae\u00af\u0005\b\u0000\u0000\u00af\u00b1\u0001\u0000\u0000\u0000\u00b0"+
		"\u0094\u0001\u0000\u0000\u0000\u00b0\u009c\u0001\u0000\u0000\u0000\u00b0"+
		"\u00a6\u0001\u0000\u0000\u0000\u00b1\u001d\u0001\u0000\u0000\u0000\u00b2"+
		"\u00b6\u0005\u0016\u0000\u0000\u00b3\u00b5\u0003 \u0010\u0000\u00b4\u00b3"+
		"\u0001\u0000\u0000\u0000\u00b5\u00b8\u0001\u0000\u0000\u0000\u00b6\u00b4"+
		"\u0001\u0000\u0000\u0000\u00b6\u00b7\u0001\u0000\u0000\u0000\u00b7\u00b9"+
		"\u0001\u0000\u0000\u0000\u00b8\u00b6\u0001\u0000\u0000\u0000\u00b9\u00ba"+
		"\u0005\u0017\u0000\u0000\u00ba\u001f\u0001\u0000\u0000\u0000\u00bb\u00c5"+
		"\u0003\"\u0011\u0000\u00bc\u00c0\u0005\u0018\u0000\u0000\u00bd\u00bf\u0003"+
		"\"\u0011\u0000\u00be\u00bd\u0001\u0000\u0000\u0000\u00bf\u00c2\u0001\u0000"+
		"\u0000\u0000\u00c0\u00be\u0001\u0000\u0000\u0000\u00c0\u00c1\u0001\u0000"+
		"\u0000\u0000\u00c1\u00c3\u0001\u0000\u0000\u0000\u00c2\u00c0\u0001\u0000"+
		"\u0000\u0000\u00c3\u00c5\u0005\u0019\u0000\u0000\u00c4\u00bb\u0001\u0000"+
		"\u0000\u0000\u00c4\u00bc\u0001\u0000\u0000\u0000\u00c5!\u0001\u0000\u0000"+
		"\u0000\u00c6\u00c7\u0003\u001a\r\u0000\u00c7\u00c8\u0003$\u0012\u0000"+
		"\u00c8#\u0001\u0000\u0000\u0000\u00c9\u00ca\u0005\u001a\u0000\u0000\u00ca"+
		"\u00cb\u0005-\u0000\u0000\u00cb\u00d4\u0005\b\u0000\u0000\u00cc\u00cd"+
		"\u0005\u001b\u0000\u0000\u00cd\u00ce\u0003\n\u0005\u0000\u00ce\u00cf\u0005"+
		"\u001c\u0000\u0000\u00cf\u00d0\u0005%\u0000\u0000\u00d0\u00d1\u0005\n"+
		"\u0000\u0000\u00d1\u00d2\u0005\u001d\u0000\u0000\u00d2\u00d4\u0001\u0000"+
		"\u0000\u0000\u00d3\u00c9\u0001\u0000\u0000\u0000\u00d3\u00cc\u0001\u0000"+
		"\u0000\u0000\u00d4%\u0001\u0000\u0000\u0000\u00d5\u00d9\u0005\u0018\u0000"+
		"\u0000\u00d6\u00d8\u0003(\u0014\u0000\u00d7\u00d6\u0001\u0000\u0000\u0000"+
		"\u00d8\u00db\u0001\u0000\u0000\u0000\u00d9\u00d7\u0001\u0000\u0000\u0000"+
		"\u00d9\u00da\u0001\u0000\u0000\u0000\u00da\u00dc\u0001\u0000\u0000\u0000"+
		"\u00db\u00d9\u0001\u0000\u0000\u0000\u00dc\u00e4\u0005\u0019\u0000\u0000"+
		"\u00dd\u00df\u0003(\u0014\u0000\u00de\u00dd\u0001\u0000\u0000\u0000\u00df"+
		"\u00e2\u0001\u0000\u0000\u0000\u00e0\u00de\u0001\u0000\u0000\u0000\u00e0"+
		"\u00e1\u0001\u0000\u0000\u0000\u00e1\u00e4\u0001\u0000\u0000\u0000\u00e2"+
		"\u00e0\u0001\u0000\u0000\u0000\u00e3\u00d5\u0001\u0000\u0000\u0000\u00e3"+
		"\u00e0\u0001\u0000\u0000\u0000\u00e4\'\u0001\u0000\u0000\u0000\u00e5\u00e6"+
		"\u0003\u001a\r\u0000\u00e6\u00e7\u0005\u001e\u0000\u0000\u00e7\u00e8\u0005"+
		")\u0000\u0000\u00e8\u00e9\u0005\n\u0000\u0000\u00e9\u00ea\u0005)\u0000"+
		"\u0000\u00ea\u00eb\u0005\n\u0000\u0000\u00eb\u00ec\u0003*\u0015\u0000"+
		"\u00ec\u00ed\u0005\u001f\u0000\u0000\u00ed)\u0001\u0000\u0000\u0000\u00ee"+
		"\u00ef\u0007\u0002\u0000\u0000\u00ef+\u0001\u0000\u0000\u0000\u00f0\u00f1"+
		"\u0005!\u0000\u0000\u00f1\u00f2\u0005%\u0000\u0000\u00f2\u00f3\u0005\b"+
		"\u0000\u0000\u00f3-\u0001\u0000\u0000\u0000\u00f4\u00f6\u00030\u0018\u0000"+
		"\u00f5\u00f4\u0001\u0000\u0000\u0000\u00f6\u00f9\u0001\u0000\u0000\u0000"+
		"\u00f7\u00f5\u0001\u0000\u0000\u0000\u00f7\u00f8\u0001\u0000\u0000\u0000"+
		"\u00f8\u0103\u0001\u0000\u0000\u0000\u00f9\u00f7\u0001\u0000\u0000\u0000"+
		"\u00fa\u00fe\u0005\u0018\u0000\u0000\u00fb\u00fd\u00030\u0018\u0000\u00fc"+
		"\u00fb\u0001\u0000\u0000\u0000\u00fd\u0100\u0001\u0000\u0000\u0000\u00fe"+
		"\u00fc\u0001\u0000\u0000\u0000\u00fe\u00ff\u0001\u0000\u0000\u0000\u00ff"+
		"\u0101\u0001\u0000\u0000\u0000\u0100\u00fe\u0001\u0000\u0000\u0000\u0101"+
		"\u0103\u0005\u0019\u0000\u0000\u0102\u00f7\u0001\u0000\u0000\u0000\u0102"+
		"\u00fa\u0001\u0000\u0000\u0000\u0103/\u0001\u0000\u0000\u0000\u0104\u0105"+
		"\u0003\u001a\r\u0000\u0105\u0106\u0005\u001a\u0000\u0000\u0106\u0107\u0005"+
		"-\u0000\u0000\u0107\u0108\u0005\b\u0000\u0000\u01081\u0001\u0000\u0000"+
		"\u0000\u0109\u010d\u0005\"\u0000\u0000\u010a\u010c\u00034\u001a\u0000"+
		"\u010b\u010a\u0001\u0000\u0000\u0000\u010c\u010f\u0001\u0000\u0000\u0000"+
		"\u010d\u010b\u0001\u0000\u0000\u0000\u010d\u010e\u0001\u0000\u0000\u0000"+
		"\u010e\u0110\u0001\u0000\u0000\u0000\u010f\u010d\u0001\u0000\u0000\u0000"+
		"\u0110\u0111\u0005#\u0000\u0000\u01113\u0001\u0000\u0000\u0000\u0112\u011c"+
		"\u00036\u001b\u0000\u0113\u0117\u0005\u0018\u0000\u0000\u0114\u0116\u0003"+
		"6\u001b\u0000\u0115\u0114\u0001\u0000\u0000\u0000\u0116\u0119\u0001\u0000"+
		"\u0000\u0000\u0117\u0115\u0001\u0000\u0000\u0000\u0117\u0118\u0001\u0000"+
		"\u0000\u0000\u0118\u011a\u0001\u0000\u0000\u0000\u0119\u0117\u0001\u0000"+
		"\u0000\u0000\u011a\u011c\u0005\u0019\u0000\u0000\u011b\u0112\u0001\u0000"+
		"\u0000\u0000\u011b\u0113\u0001\u0000\u0000\u0000\u011c5\u0001\u0000\u0000"+
		"\u0000\u011d\u011e\u0003\u001a\r\u0000\u011e\u011f\u00038\u001c\u0000"+
		"\u011f7\u0001\u0000\u0000\u0000\u0120\u012d\u0005$\u0000\u0000\u0121\u0122"+
		"\u0005\u001b\u0000\u0000\u0122\u0123\u0003\n\u0005\u0000\u0123\u0124\u0005"+
		"\u001c\u0000\u0000\u0124\u0125\u0005%\u0000\u0000\u0125\u0126\u0005\n"+
		"\u0000\u0000\u0126\u0127\u0005\u001d\u0000\u0000\u0127\u012d\u0001\u0000"+
		"\u0000\u0000\u0128\u0129\u0005\u001b\u0000\u0000\u0129\u012a\u0005)\u0000"+
		"\u0000\u012a\u012b\u0005\n\u0000\u0000\u012b\u012d\u0005\u001d\u0000\u0000"+
		"\u012c\u0120\u0001\u0000\u0000\u0000\u012c\u0121\u0001\u0000\u0000\u0000"+
		"\u012c\u0128\u0001\u0000\u0000\u0000\u012d9\u0001\u0000\u0000\u0000\u0014"+
		"?ELs\u007f\u00b0\u00b6\u00c0\u00c4\u00d3\u00d9\u00e0\u00e3\u00f7\u00fe"+
		"\u0102\u010d\u0117\u011b\u012c";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}