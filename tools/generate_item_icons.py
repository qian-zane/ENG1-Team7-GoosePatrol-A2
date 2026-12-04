from pathlib import Path
import struct
import zlib

OUT = Path("assets/textures/items")
OUT.mkdir(parents=True, exist_ok=True)

class Icon:
    def __init__(self):
        self.p = bytearray(32 * 32 * 4)

    def rect(self, x, y, w, h, color):
        c = bytes.fromhex(color.ljust(8, "f"))
        for yy in range(max(0,y), min(32,y+h)):
            for xx in range(max(0,x), min(32,x+w)):
                i = (yy*32+xx)*4
                self.p[i:i+4] = c

    def circle(self, x, y, r, color):
        for yy in range(y-r,y+r+1):
            for xx in range(x-r,x+r+1):
                if (xx-x)**2+(yy-y)**2 <= r*r:
                    self.rect(xx,yy,1,1,color)

    def save(self, name):
        def chunk(t,d):
            return (struct.pack(">I",len(d))+t+d+
                    struct.pack(">I",zlib.crc32(t+d)&0xffffffff))

        raw = b"".join(
            b"\0"+self.p[y*128:(y+1)*128]
            for y in range(32)
        )

        data = b"\x89PNG\r\n\x1a\n"
        data += chunk(b"IHDR",struct.pack(
            ">IIBBBBB",32,32,8,6,0,0,0))
        data += chunk(b"IDAT",zlib.compress(raw))
        data += chunk(b"IEND",b"")

        (OUT / (name+".png")).write_bytes(data)

# Rubber duck
a=Icon()
a.circle(14,21,10,"ac751d")
a.circle(14,20,9,"f6ca36")
a.circle(22,11,7,"ac751d")
a.circle(22,10,6,"ffe25b")
a.rect(26,12,5,4,"f48a24")
a.rect(23,8,2,2,"29252c")
a.circle(11,19,4,"ffe884")
a.save("rubber-duck")

# Frozen peas
a=Icon()
a.rect(5,5,22,24,"234e60")
a.rect(7,7,18,20,"9ddfe8")
a.rect(7,8,18,4,"d8f5ff")
for x,y in [(11,16),(20,15),(15,23),(22,22)]:
    a.circle(x,y,4,"327a48")
    a.circle(x-1,y-1,3,"8dd66c")
a.rect(9,5,14,2,"ffffff")
a.save("frozen-peas")

# Golden corn
a=Icon()
a.rect(10,3,12,24,"a76b21")
a.rect(12,4,8,22,"f6bf35")
for y in range(5,25,4):
    for x in [12,16]:
        a.rect(x,y,3,3,"ffe78b")
a.rect(6,15,5,12,"397447")
a.rect(21,13,5,13,"397447")
a.rect(10,24,12,5,"58954b")
a.save("golden-corn")

# Umbrella
a=Icon()
a.circle(16,13,13,"594579")
a.circle(16,13,11,"b98bd8")
a.rect(0,14,32,18,"00000000")
a.rect(15,13,2,14,"b5bdca")
a.rect(15,26,7,3,"b5bdca")
a.rect(20,23,3,5,"b5bdca")
a.rect(4,13,24,2,"594579")
a.rect(15,1,2,3,"594579")
a.save("umbrella")

# Time watch
a=Icon()
a.rect(12,1,8,5,"9b7b3d")
a.circle(16,18,13,"70502e")
a.circle(16,18,11,"e6bb58")
a.circle(16,18,8,"fff2cb")
a.rect(15,11,2,8,"364050")
a.rect(16,17,6,2,"364050")
a.circle(16,18,2,"364050")
a.save("time-watch")

# Picnic basket
a=Icon()
a.circle(16,13,10,"754625")
a.circle(16,13,7,"00000000")
a.rect(3,13,26,16,"754625")
a.rect(5,15,22,12,"c58d48")
for y in [17,21,25]:
    a.rect(5,y,22,2,"8e5a2e")
for x in [9,16,23]:
    a.rect(x,15,2,12,"e6b36d")
a.rect(4,12,24,5,"e3b374")
a.rect(7,12,6,3,"e17c72")
a.save("picnic-basket")

# Mystery potion
a=Icon()
a.circle(16,20,11,"49345e")
a.circle(16,20,9,"9d59ce")
a.rect(11,5,10,10,"49345e")
a.rect(13,6,6,9,"d2a6ed")
a.rect(10,2,12,5,"a47a48")
a.rect(11,18,4,7,"dba5ff")
a.circle(21,23,3,"e8c4ff")
a.save("mystery-potion")

print("Seven original pixel icons generated.")
