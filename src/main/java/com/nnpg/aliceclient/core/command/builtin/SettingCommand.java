package com.nnpg.aliceclient.core.command.builtin;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.access.b.er;
import com.nnpg.aliceclient.access.b.gV;
import com.nnpg.aliceclient.access.b.lA;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.command.arguments.SettingArgumentType;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.core.setting.Setting;
import java.util.Objects;
public final class SettingCommand extends Command {
   private static final String VALUE = "value";
   private final Modules modules;
public SettingCommand(Modules var1) {
      super("setting", "Shows a module setting, or sets it when a value is given.", "s");
      this.modules = Objects.requireNonNull(var1, "modules");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      var1.then(
         argument("module", new lA(this.modules))
            .then(((RequiredArgumentBuilder)argument("setting", new SettingArgumentType()).executes(var1x -> {
               this.show(lA.a(var1x), SettingArgumentType.get(var1x));
               return 1;
            })).then(argument("value", StringArgumentType.greedyString()).executes(var1x -> {
               this.change(lA.a(var1x), SettingArgumentType.get(var1x), (String)var1x.getArgument("value", String.class));
               return 1;
            })))
      );
   }

   private void show(Module var1, Setting<?> var2) {
      this.info("%s of %s is %s.", var2.title, var1.title, var2);
   }

   private void change(Module var1, Setting<?> var2, String var3) throws CommandSyntaxException {
      if (!var2.parse(var3)) {
         throw er.a(var2.title + " does not accept \"" + var3 + "\".");
      }

      this.info("%s of %s set to %s.", var2.title, var1.title, var2);
   }

   static {
      _NJd2q7dxedTdeIy/* $VF was: 7NJd2q7dxedTdeIy */();
   }

@GeneratedMethod
   private static void _NJd2q7dxedTdeIy/* $VF was: 7NJd2q7dxedTdeIy */() {
      "module" = TFHmbwjRIL1eTkbS(new char[]{'䁝', '逶', '깦', '쌞', '䍰', '枺'}, 11009L, 1186465864);
      "value" = TFHmbwjRIL1eTkbS(new char[]{'푖', 'ⶰ', '쁓', 'ꓮ', '\uf551'}, 36187L, -1035807454);
      "setting" = TFHmbwjRIL1eTkbS(new char[]{'끑', '꜈', '\uf0a6', '\ueb9f', '쌷', '憻', '㎈'}, 1833L, 1822613039);
      "s" = TFHmbwjRIL1eTkbS(new char[]{'馥'}, 58324L, 1680721110);
      "modules" = TFHmbwjRIL1eTkbS(new char[]{'䋳', '蚂', '彎', '覊', '\ue012', '\ue450', '搼'}, 63445L, 1799301903);
      "Shows a module setting, or sets it when a value is given." = TFHmbwjRIL1eTkbS(
         new char[]{
            '윓',
            '⦡',
            '徰',
            '놨',
            '냝',
            'ᝅ',
            '\ud8e7',
            'ﯯ',
            '܇',
            '䈦',
            '\ud86f',
            '韮',
            '秀',
            '캘',
            '▯',
            '雬',
            '\uaa37',
            '䉡',
            '\ued83',
            'ἒ',
            '⸒',
            '㲺',
            '\udd93',
            '\u0dff',
            '縱',
            '㵯',
            '匿',
            '䯨',
            '\uf479',
            '鐫',
            '\ud8ac',
            '\uf0ff',
            '\uecd7',
            '\u2fd9',
            '\u20ce',
            '釈',
            '텄',
            '硚',
            '챑',
            '\ue79f',
            'ਏ',
            '蘍',
            '䔜',
            '\ue85e',
            '蜀',
            '师',
            '\ue50b',
            '\uec5f',
            '詟',
            '狆',
            '뀛',
            '儜',
            '斗',
            '괋',
            '櫛',
            '֙',
            '琒'
         },
         90571L,
         -90624542
      );
      "%s of %s is %s." = TFHmbwjRIL1eTkbS(
         new char[]{'ꔍ', '\u0c4e', 'ᄻ', '㋜', '匰', '⤕', '鶻', '❴', '杼', '─', '㏨', '츫', '友', '桌', '\ue6b0'}, 46919L, -2070146878
      );
      "\"." = TFHmbwjRIL1eTkbS(new char[]{'ᶈ', '歙'}, 90293L, 1652777125);
      " does not accept \"" = TFHmbwjRIL1eTkbS(
         new char[]{'붸', '\ue50f', '\ueecd', '⧲', '輻', '뿗', '鸨', 'ﲨ', '昌', '哟', '駻', '跨', '\ue4bd', '챸', 'ⷎ', '軻', '庸', '\u2e73'}, 14727L, 1352732430
      );
      "%s of %s set to %s." = TFHmbwjRIL1eTkbS(
         new char[]{'赑', '勲', '뼻', '\ue700', '衺', '✥', '击', '게', '洎', 'ᙘ', '❪', '셿', '엎', '⧛', '捱', '\uf80f', '魓', 'ꍂ', '嚼'}, 19055L, -1341296045
      );
   }
}
