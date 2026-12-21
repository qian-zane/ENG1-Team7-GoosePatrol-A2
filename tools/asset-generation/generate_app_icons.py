from pathlib import Path
from PIL import Image, ImageDraw

root=Path(__file__).resolve().parents[2]
source=root/"assets/textures/geese/goose.png"
target=root/"lwjgl3/src/main/resources"

sprite=Image.open(source).convert("RGBA")
sprite=sprite.crop(sprite.getbbox())

canvas=Image.new("RGBA",(128,128),(0,0,0,0))
draw=ImageDraw.Draw(canvas)
draw.rounded_rectangle(
    (4,4,123,123),radius=24,
    fill="#244B39",outline="#D8C98A",width=4
)

sprite.thumbnail((94,94),Image.Resampling.NEAREST)
canvas.alpha_composite(
    sprite,((128-sprite.width)//2,(128-sprite.height)//2)
)

for size in (128,64,32,16):
    p=target/f"goose-patrol{size}.png"
    canvas.resize(
        (size,size),Image.Resampling.NEAREST
    ).save(p)
    print("Generated:",p.name)
