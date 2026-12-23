import re
def port(v,f,s):
 old=v.startswith('1.')
 minor=int(v.split('.')[2]) if old and v.count('.')>1 else 0
 rev=0 if old else int(v.split('.')[1])
 if rev<4:
  s=s.replace('afterForeground(screen).register((s,g)','afterForeground(screen).register((s,g,mouseX,mouseY,partialTick)').replace('extractRenderState(GuiGraphicsExtractor g)','extractRenderState(GuiGraphicsExtractor g,int mouseX,int mouseY,float partialTick)').replace('super.extractRenderState(g);','super.extractRenderState(g,mouseX,mouseY,partialTick);')
  s=s.replace('e.isLeftMouse()','e.button()==0').replace('.tooltip(Component.literal(tip))','.tooltip(net.minecraft.client.gui.components.Tooltip.create(Component.literal(tip)))')
  s=re.sub(r'(\w+)\.setVisible\(([^)]+)\)',r'\1.visible=\2',s)
 if rev<3:
  s=s.replace('InputConstants.Type.KEYBOARD','InputConstants.Type.KEYSYM').replace('p.swing(rodHand,p.getItemInHand(rodHand).getInteractAnimation(),false);','p.swing(rodHand);').replace('                    p.itemUsed(rodHand);\n','')
 if rev<2:
  s=s.replace('mc.gui.screen()','mc.screen').replace('mc.gui.overlay()','mc.getOverlay()').replace('mc.gui.setScreen','mc.setScreen')
 if rev==1:s=s.replace("afterForeground","afterExtract")
 if old and minor<5:s=s.replace("moveVector=new Vec2(0,amount);","forwardImpulse=amount; leftImpulse=0;")
 if not old:return s
 s=s.replace('ContainerInput','ClickType').replace('handleClickType','handleInventoryMouseClick').replace('GuiGraphicsExtractor','GuiGraphics').replace('extractRenderState','render')
 s=s.replace('client.keymapping.v1.KeyMappingHelper','client.keybinding.v1.KeyBindingHelper').replace('KeyMappingHelper.registerKeyMapping','KeyBindingHelper.registerKeyBinding')
 s=s.replace('afterForeground','afterRender').replace('Screens.getWidgets','Screens.getButtons').replace('g.item(','g.renderItem(').replace('g.text(','g.drawString(').replace('g.centeredText(','g.drawCenteredString(').replace('g.outline(','g.renderOutline(')
 s=re.sub(r'\.sendOverlayMessage\((Component\.literal\(.*?\))\);',r'.displayClientMessage(\1,true);',s,flags=re.S)
 if minor in (9,10):s=s.replace("g.renderOutline(","g.submitOutline(")
 if minor<11:
  s=s.replace('Identifier','ResourceLocation').replace(' || s.is(ItemTags.SPEARS)','').replace('Items.DIAMOND_SPEAR,','').replace(' LUNGE,','')
 if f=='BatchKeys':
  s=s.replace('private BatchKeys()', 'private static KeyMapping planner;\n    private BatchKeys()').replace('KeyMapping.get(PREFIX + "library")','planner').replace('return KeyBindingHelper.registerKeyBinding(create(action, code, order));','var key=KeyBindingHelper.registerKeyBinding(create(action, code, order)); if (action.equals("library")) planner=key; return key;')
  if minor<9:s=re.sub('static final KeyMapping.Category CATEGORY = .*?;','static final String CATEGORY="key.category.batch_grindstone.stillwater";',s,flags=re.S)
  s=s.replace('code, CATEGORY, order','code, CATEGORY')
 if minor<9:
  s=s.replace('allowMouseClick(screen).register((s,e)','allowMouseClick(screen).register((s,clickX,clickY,mouseButton)').replace('e.button()==0','mouseButton==0')
  if f in ['BatchAnvilPanel','BatchClient','BatchStoragePanel']:s=s.replace('e.x()','clickX').replace('e.y()','clickY')
 if minor<6:s=s.replace('g.nextStratum();','')
 if minor<5:s=s.replace('getSelectedSlot()','selected').replace('.setSelectedSlot(','.selected=(')
 if minor<2:
  s=s.replace('|| !s.has(DataComponents.CONSUMABLE)','').replace('result instanceof InteractionResult.Success','result.consumesAction()')
  if f=='BatchFetch':s=s.replace('import net.minecraft.world.entity.player.Input;','').replace('forward(Input input)','forward(boolean manual)').replace('!Input.EMPTY.equals(input)','manual')
  if f=='BatchWalkMixin':
   s=s.replace('net.minecraft.client.player.ClientInput','net.minecraft.client.player.Input').replace('extends ClientInput','extends Input').replace('import net.minecraft.world.entity.player.Input;','').replace('walk(CallbackInfo','walk(boolean slow,float scale,CallbackInfo').replace('BatchFetch.forward(keyPresses)','BatchFetch.forward(up||down||left||right||jumping||shiftKeyDown)').replace('keyPresses=new Input(true,false,false,false,BatchFetch.jump(),false,false);','up=true; jumping=BatchFetch.jump();').replace('moveVector=new Vec2(0,amount);','forwardImpulse=amount; leftImpulse=0;')
 return s

def mixin(s,version):
 if not version.startswith("1."):return s
 return (s.replace('@Accessor("biting")','@Accessor("field_23232")')
          .replace('method="startUseItem"','method="method_1583"')
          .replace('method="tick"','method="method_3129"')
          .replace('method="setData(II)V"','method="method_7606(II)V"')
          .replace('Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItem(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;', 'Lnet/minecraft/class_636;method_2919(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;'))
