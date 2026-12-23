// Part 1 practice — photo groups p1_ph_211..p1_ph_220 (CC0 photos from Wikimedia Commons, see tools/photos/photos.json).
// They replace the ten description-only sample groups p1_g0001..p1_g0010: every Part 1 item has a photo, as in the real test.
@p1_ph_211 p=1 d=2 t=general img=p1_ph_211.jpg
img: Several small potted plants stand in a row on a wooden windowsill. Through the window, calm gray water and an old pier can be seen. No people are visible.
? _ | listening.photo_state | person_absent
* Some plants have been placed on a windowsill.
- A window is being opened.
- Some boats are sailing past a pier.
- Someone is watering the plants.
= Chậu cây đặt trên bậu cửa sổ. Không có người, không có thuyền.
~ windowsill, pier

@p1_ph_212 p=1 d=3 t=travel img=p1_ph_212.jpg
img: A group of people, several wearing hats, are standing together on a pedestrian street. Large round planters full of flowers are beside them, and one woman is pointing at something.
? _ | listening.photo_action |
* Some people are standing near some planters.
- Some people are sitting on benches.
- Flowers are being planted in pots.
- A group is getting on a tour bus.
= Nhóm người đứng cạnh các bồn hoa lớn.
~ planter, pedestrian street

@p1_ph_213 p=1 d=3 t=retail img=p1_ph_213.jpg
img: Rows of sandals and slippers cover the walls of a small shop front. A woman is sitting on a low stool in the doorway, looking at her phone. A cardboard box is on the ground beside her.
? _ | listening.photo_action | wrong_action
* A woman is seated at the entrance of a shop.
- A woman is trying on some sandals.
- A woman is closing the shop for the day.
- A woman is carrying a box into the store.
= Người phụ nữ ngồi ở cửa tiệm. Không thử dép, không bê hộp.
~ entrance, stool

@p1_ph_214 p=1 d=4 t=retail img=p1_ph_214.jpg
img: Shelves along a wall are filled with pairs of shoes and shoe boxes. Price labels are attached to the edges of the shelves. No people are visible.
? _ | listening.photo_state | person_absent
* Footwear is being displayed on shelves.
- Some shoes are being polished.
- A customer is paying for some shoes.
- Some shelves are being assembled.
= "is being displayed" mô tả trạng thái trưng bày, không cần người. Không ai đang đánh giày hay lắp kệ.
~ footwear, label

@p1_ph_215 p=1 d=4 t=outdoors img=p1_ph_215.jpg
img: An open-sided shelter with a tiled roof stands in a park. The roof rests on many thin posts, and palm trees surround it. The ground beneath it is shaded. No people are visible.
? _ | listening.photo_state | person_absent
* A roof is supported by several posts.
- Some people have gathered under a shelter.
- Tiles are being put on a roof.
- Some palm trees are being trimmed.
= Mái được đỡ bằng nhiều cột. Không có người, không có ai làm việc.
~ shelter, post

@p1_ph_216 p=1 d=2 t=housing img=p1_ph_216.jpg
img: A large tree stands on a green lawn in front of some brick houses. A paved path curves along the edge of the grass. No people are visible.
? _ | listening.photo_state | person_absent
* A path curves past a lawn.
- Some houses are being built.
- A man is mowing the grass.
- Leaves have been raked into piles.
= Lối đi uốn quanh bãi cỏ.
~ lawn, curve

@p1_ph_217 p=1 d=3 t=outdoors img=p1_ph_217.jpg
img: A small gray-blue cottage stands at the edge of a lake. A strip of grass leads down to the water, and trees with orange leaves grow beside the house. No people are visible.
? _ | listening.photo_state | person_absent
* A small building is located near the water.
- Some people are swimming in the lake.
- A boat is being pulled onto the shore.
- A fence surrounds the house.
= Căn nhà nhỏ nằm cạnh hồ. Không có người, không có hàng rào.
~ cottage, shore

@p1_ph_218 p=1 d=3 t=transportation img=p1_ph_218.jpg
img: A red truck with the number 57 on its side is driving along a wide city street. Tall apartment buildings line the road behind it.
? _ | listening.photo_action |
* A truck is traveling along a road.
- A truck is parked in a garage.
- Some boxes are being loaded onto a truck.
- Some pedestrians are crossing the street.
= Xe tải đang chạy trên đường phố.
~ travel along, line

@p1_ph_219 p=1 d=4 t=outdoors img=p1_ph_219.jpg
img: A calm river flows through a city. Buildings and trees along both banks are reflected in the water, and a bridge crosses the river in the distance. No boats or people are visible.
? _ | listening.photo_state | person_absent
* Some buildings are reflected in the water.
- Some boats are tied up along the river.
- A bridge is being repaired.
- Some people are fishing from the bank.
= Các tòa nhà phản chiếu trên mặt nước. Không có thuyền, không có người.
~ reflect, bank

@p1_ph_220 p=1 d=4 t=dining img=p1_ph_220.jpg
img: An outdoor restaurant terrace has tables covered with red and yellow cloths. Two men in white shirts are standing and talking near the entrance. The building has arched windows, and a palm plant grows by the door.
? _ | listening.photo_action | wrong_action
* Two men are standing near some tables.
- The men are serving food to some customers.
- Some tablecloths are being washed.
- Some umbrellas have been opened over the tables.
= Hai người đàn ông đứng nói chuyện gần bàn. Không phục vụ món, không có ô che.
~ terrace, arched
