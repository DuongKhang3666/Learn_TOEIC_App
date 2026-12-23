// Full test 14 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f14_p1_01 p=1 d=1 t=retail u=TEST img=f14_p1_01.jpg
img: A long light-blue service counter stands in a store. Two employees are behind the counter, and a customer in an orange top is standing in front of it.
? _ | listening.photo_action |
* A customer is standing at a counter.
- A customer is paying with a credit card.
- Employees are painting a counter.
- A woman is carrying a shopping basket.
= Khách đứng trước quầy; không thấy thanh toán bằng thẻ.
~ counter, employee

@f14_p1_02 p=1 d=2 t=transportation u=TEST img=f14_p1_02.jpg
img: A large white boat is tied up along a paved dock with metal railings. A flag is flying from the back of the boat. The sky is partly cloudy.
? _ | listening.photo_state | person_absent
* A boat is docked next to a walkway.
- Passengers are getting off a boat.
- A boat is sailing on the open sea.
- Some railings are being installed.
= Thuyền neo cạnh lối đi; không có hành khách.
~ dock, railing

@f14_p1_03 p=1 d=3 t=travel u=TEST img=f14_p1_03.jpg
img: Several people are standing and sitting on a wide concrete platform beside a river. A metal ramp leads down to a floating dock.
? _ | listening.photo_action |
* Some people are gathered near the water.
- Some people are swimming in a river.
- Some people are rowing a boat.
- A ramp is being built.
= Mọi người tụ tập gần mặt nước.
~ ramp, floating dock

@f14_p1_04 p=1 d=3 t=travel u=TEST img=f14_p1_04.jpg
img: Trees with autumn leaves stand on a grassy field. Many camper vans are parked in a row in the distance. No one is visible.
? _ | listening.photo_state | person_absent
* Some vehicles are parked beyond a field.
- Some campers are putting up a tent.
- Leaves are being raked from the grass.
- A field is being mowed.
= Xe cắm trại đậu phía xa sau bãi cỏ.
~ camper van, field

@f14_p1_05 p=1 d=4 t=transportation u=TEST img=f14_p1_05.jpg
img: An old dark-green car is parked by the curb of a quiet street under large trees. Other cars are parked farther along the street. No people are present.
? _ | listening.photo_state | person_absent
* A car has been parked at the side of a road.
- A car is being washed on the street.
- A mechanic is repairing a car.
- Traffic is stopped at a signal.
= Xe đậu bên lề đường; không ai rửa hay sửa xe.
~ curb, park

@f14_p1_06 p=1 d=4 t=retail u=TEST img=f14_p1_06.jpg
img: A shop with a large display window stands in an old stone building. Products are displayed on shelves behind the glass. The entrance is beside the window, and no one is outside.
? _ | listening.photo_state | person_absent
* Some merchandise is on display behind a window.
- A shopper is entering a store.
- A window display is being arranged.
- A sign is being removed from a building.
= Hàng trưng bày sau kính; không có người.
~ merchandise, display

// Part 2 — 25 question-response items
@f14_p2_01 p=2 d=1 t=office u=TEST
> M CA: Where are the spare keys to the storage room kept?
? _ | listening.wh_question | wrong_wh
* In the top drawer of the front desk.
- Every Monday morning.
- I'll keep it in mind.
= Hỏi Where.

@f14_p2_02 p=2 d=1 t=events u=TEST
> W US: When does registration open for the marketing summit?
? _ | listening.wh_question | wrong_wh
* On the first of next month.
- At the Hilton downtown.
- About three hundred dollars.
= Hỏi When.

@f14_p2_03 p=2 d=1 t=dining u=TEST
> M UK: What's today's soup?
? _ | listening.wh_question | wrong_wh
* Tomato and basil.
- A small bowl, please.
- It's quite hot today.
= Hỏi What.

@f14_p2_04 p=2 d=1 t=transportation u=TEST
> W AU: Does this train stop at Elm Park?
? _ | listening.yes_no |
* Yes, it's the third stop.
- I'll park the car there.
- It's an express ticket.
= Có, ga thứ ba.

@f14_p2_05 p=2 d=2 t=hr u=TEST
> M US: Who's replacing Ms. Garcia while she's on leave?
? _ | listening.wh_question | wrong_wh
* Someone from the Chicago office.
- For about six weeks.
- She left at noon.
= Hỏi Who.

@f14_p2_06 p=2 d=2 t=retail u=TEST
> W CA: How much is the delivery charge for this sofa?
? _ | listening.wh_question | wrong_wh
* It's free within the city.
- By Thursday at the latest.
- In dark blue.
= Hỏi How much.

@f14_p2_07 p=2 d=2 t=technology u=TEST
> M AU: Do you want a laptop or a desktop computer for your new office?
? _ | listening.choice |
* A laptop, since I travel a lot.
- Yes, I'd like a computer.
- It's on my desk.
= Chọn laptop.

@f14_p2_08 p=2 d=2 t=office u=TEST
> W UK: Could you sign for this package?
? _ | listening.request |
* Sure, where should I sign?
- I sent it last week.
- It's a large sign.
= Đồng ý ký nhận.

@f14_p2_09 p=2 d=2 t=finance u=TEST
> M CA: Did you file the tax forms already?
? _ | listening.yes_no |
* I'm finishing them now.
- They're in the filing cabinet.
- About ten percent.
= Đang hoàn thành.

@f14_p2_10 p=2 d=2 t=travel u=TEST
> W US: Why was the flight to Rome canceled?
? _ | listening.wh_question |
* There's a storm over the Alps.
- I booked it online.
- At Gate 9.
= Lý do: bão.

@f14_p2_11 p=2 d=3 t=marketing u=TEST
> M UK: The new commercial will air during the football final.
? _ | listening.statement |
* That will reach a huge audience.
- I'm not a fan of commercials.
- The air conditioner is broken.
= Trần thuật → bình luận.

@f14_p2_12 p=2 d=3 t=management u=TEST
> W AU: Shouldn't we review the contract with a lawyer first?
? _ | listening.negative_question |
* Our legal team already checked it.
- He's a very good lawyer.
- The contract is two pages long.
= Pháp chế đã xem.

@f14_p2_13 p=2 d=3 t=office u=TEST
> M US: Let's order more chairs for the training room.
? _ | listening.suggestion |
* How many do you think we need?
- The training was yesterday.
- Yes, they're comfortable.
= Đề xuất → hỏi số lượng.

@f14_p2_14 p=2 d=3 t=retail u=TEST
> W CA: How long is the warranty on this camera?
? _ | listening.wh_question |
* Two years from the purchase date.
- It's a digital camera.
- I've had it for a while.
= Hỏi How long.

@f14_p2_15 p=2 d=3 t=events u=TEST
> M AU: The caterer can't come until six thirty.
? _ | listening.statement |
* Then let's start the speeches first.
- The food was delicious.
- About thirty guests.
= Trần thuật → điều chỉnh kế hoạch.

@f14_p2_16 p=2 d=3 t=hr u=TEST
> W UK: Can you tell me where the HR office is?
? _ | listening.indirect_question |
* It's on the fifth floor.
- I'll tell her tomorrow.
- Human resources manager.
= Câu hỏi gián tiếp → tầng 5.

@f14_p2_17 p=2 d=3 t=shipping u=TEST
> M CA: Which shipping company do we usually use?
? _ | listening.wh_question |
* It depends on the destination.
- A large shipment.
- Every Tuesday.
= Tùy điểm đến.

@f14_p2_18 p=2 d=4 t=dining u=TEST
> W US: You've tried the new Thai restaurant, haven't you?
? _ | listening.tag_question |
* Not yet, but I've heard it's good.
- I'll try it on.
- A table for two.
= Câu hỏi đuôi → chưa.

@f14_p2_19 p=2 d=4 t=technology u=TEST
> M UK: Would you like me to update the software on your phone?
? _ | listening.offer |
* That would be great, thanks.
- I bought it last year.
- The update was released.
= Lời đề nghị → nhận lời.

@f14_p2_20 p=2 d=4 t=finance u=TEST
> W AU: Who's presenting the quarterly results?
? _ | listening.wh_question |
* The CFO, I believe.
- They were better than expected.
- In the boardroom.
= Hỏi Who.

@f14_p2_21 p=2 d=4 t=housing u=TEST
> M US: Isn't the rent due on the first of the month?
? _ | listening.negative_question |
* The landlord gave us an extra week.
- It's a large apartment.
- I paid by check.
= Chủ nhà cho thêm một tuần.

@f14_p2_22 p=2 d=4 t=office u=TEST
> W CA: Why don't we move the meeting to the larger room?
? _ | listening.suggestion |
* It's already been booked.
- Because it's too small.
- The meeting is at three.
= Phòng lớn đã có người đặt.

@f14_p2_23 p=2 d=4 t=travel u=TEST
> M AU: Are you taking the bus or a taxi to the airport?
? _ | listening.choice |
* My colleague is giving me a ride.
- At six in the morning.
- Yes, I am.
= Đáp án thứ ba: đồng nghiệp chở.

@f14_p2_24 p=2 d=5 t=manufacturing u=TEST
> W UK: When will the new machines be delivered?
? _ | listening.wh_question |
* Hasn't anyone told you?
- In the main warehouse.
- They're very expensive.
= Hỏi ngược: chưa ai báo bạn sao.

@f14_p2_25 p=2 d=5 t=management u=TEST
> M CA: I think we should hire a consultant for the project.
? _ | listening.statement |
* Do we have the budget for that?
- The project was successful.
- He's consulting the manual.
= Phản hồi bằng câu hỏi về ngân sách.

// Part 3 — 13 conversations (2 three-speaker, graphics at 11-13)
@f14_p3_01 p=3 d=2 t=office u=TEST
> W AU: Hi, Leon. Do you know if the projector in Room B has been fixed? I have a presentation there at two.
> M US: Not yet. The technician is coming tomorrow.
> W AU: Oh no. Is there another projector I can use?
> M US: There's a portable one in my office. I'll bring it to Room B after lunch.
? What is the woman preparing for? | listening.detail |
* A presentation
- A job interview
- A client lunch
- A training workshop
= Thuyết trình lúc 2 giờ.
? What does the man say about the technician? | listening.detail |
* He will come tomorrow.
- He fixed the projector.
- He is on vacation.
- He is in Room B.
= Kỹ thuật viên ngày mai mới đến.
? What will the man do after lunch? | listening.next_action |
* Bring some equipment
- Call the technician
- Give a presentation
- Reserve a room
= Mang máy chiếu di động đến phòng B.
~ portable, technician

@f14_p3_02 p=3 d=2 t=retail u=TEST
> M UK: Hello, I ordered a bookshelf from your website two weeks ago, but it hasn't arrived.
> W CA: I'm sorry. May I have your order number?
> M UK: It's 4-8-1-7-2.
> W CA: Thank you. I see it was sent to your old address. I'll arrange for it to be redelivered to your current address by Friday.
? Why is the man calling? | listening.purpose |
* An order has not arrived.
- A product is damaged.
- He wants to cancel an order.
- He was charged twice.
= Giá sách chưa đến.
? What caused the problem? | listening.reason |
* An item was sent to the wrong address.
- A product was out of stock.
- The order number was wrong.
- The website was down.
= Gửi đến địa chỉ cũ.
? What will the woman do? | listening.next_action |
* Arrange a new delivery
- Offer a refund
- Send a different bookshelf
- Call the delivery driver
= Giao lại trước thứ Sáu.
~ redeliver, order number

@f14_p3_03 p=3 d=3 t=marketing u=TEST
> M CA: Thanks for joining me, Helen and Sarah. The sales figures for our new energy drink are lower than we expected.
> W UK: I think the price may be the problem. It's a dollar more than other brands.
> W US: Also, it's only sold in supermarkets. Young people buy drinks at gyms and convenience stores.
> M CA: Good points. Sarah, could you find out how much it would cost to sell it in convenience stores?
> W US: Sure, I'll contact some distributors this week.
? What product are the speakers discussing? | listening.main_idea |
* An energy drink
- A gym membership
- A snack bar
- A sports shoe
= Nước tăng lực mới.
? What does Helen think is causing a problem? | listening.reason |
* The price
- The taste
- The packaging
- The advertising
= Đắt hơn hãng khác một đô.
? What will Sarah do this week? | listening.next_action |
* Contact some distributors
- Lower the price
- Visit some gyms
- Design new packaging
= Liên hệ nhà phân phối.
~ distributor, convenience store

@f14_p3_04 p=3 d=3 t=travel u=TEST
> W US: Hi, I'd like to book a city tour for tomorrow. Do you have anything in the morning?
> M AU: Yes, there's a bus tour at nine and a walking tour at ten.
> W US: I'd prefer the walking tour. How long does it last?
> M AU: About three hours, and it ends at the Central Market, so you can have lunch there.
> W US: Sounds perfect. Can I pay by credit card?
? What does the woman want to do? | listening.purpose |
* Book a tour
- Rent a bicycle
- Buy a bus pass
- Reserve a restaurant
= Đặt tour thành phố.
? Where does the walking tour end? | listening.detail |
* At a market
- At a museum
- At a hotel
- At a bus station
= Kết thúc ở Central Market.
? What does the woman ask about? | listening.request |
* A payment method
- The tour guide's name
- Group discounts
- The weather
= Trả bằng thẻ tín dụng được không.
~ walking tour, market

@f14_p3_05 p=3 d=3 t=finance u=TEST
> M US: Hi, Clara. Have you finished checking the expense reports for the sales team?
> W AU: Almost. But Jason's report includes a dinner that cost four hundred dollars.
> M US: Our limit for client dinners is two hundred and fifty.
> W AU: I know. He says it was with six clients, though.
> M US: Then it may be fine. Ask him to send the receipt and the names of the guests.
? What are the speakers discussing? | listening.main_idea |
* An expense report
- A client's complaint
- A new sales target
- A restaurant review
= Báo cáo chi phí.
? Why does the woman mention six clients? | listening.implied_meaning | d=5
* To explain why the cost was high
- To complain about a client
- To suggest a larger restaurant
- To request a bigger budget
= Giải thích chi phí cao vì có nhiều khách.
? What does the man ask the woman to do? | listening.request |
* Request more information from a colleague
- Reject the report
- Book a dinner
- Contact the clients
= Xin hóa đơn và tên khách.
~ expense report, limit

@f14_p3_06 p=3 d=3 t=hr u=TEST
> W CA: Hi, Mr. Tan. Thanks for coming in for the interview today. Can you tell me why you're interested in this position?
> M UK: Sure. I've worked in customer service for five years, and I'd like to move into a training role.
> W CA: That's great. This job involves training new call center staff. Have you ever led training sessions?
> M UK: Yes, at my current company I trained about twenty new employees last year.
? What position is the man applying for? | listening.detail |
* A trainer
- A sales manager
- A receptionist
- A software developer
= Vị trí đào tạo nhân viên tổng đài.
? How long has the man worked in customer service? | listening.detail |
* Five years
- Two years
- Ten years
- One year
= Năm năm.
? What did the man do last year? | listening.detail |
* He trained new employees.
- He started a company.
- He worked abroad.
- He won an award.
= Đào tạo khoảng 20 nhân viên mới.
~ call center, training role

@f14_p3_07 p=3 d=3 t=housing u=TEST
> M AU: Hello, this is Sam in apartment 12. The kitchen sink is leaking.
> W US: I'm sorry to hear that. Is it a lot of water?
> M AU: Not too much, but there's a small puddle under the cabinet.
> W US: OK. Our plumber is fixing a pipe in another building right now. He'll be there in about an hour.
> M AU: That's fine. I'll put a bucket under it for now.
? What problem does the man report? | listening.problem |
* A sink is leaking.
- A light is broken.
- A door is stuck.
- The heating is off.
= Bồn rửa bị rò.
? What does the woman say about the plumber? | listening.detail |
* He is working somewhere else.
- He is on vacation.
- He will come tomorrow.
- He needs a new part.
= Đang sửa ống ở tòa khác.
? What will the man do? | listening.next_action |
* Place a container under the sink
- Call another plumber
- Turn off the water
- Clean the cabinet
= Đặt xô bên dưới.
~ leak, plumber

@f14_p3_08 p=3 d=3 t=events u=TEST
> W UK: Peter, the venue for the product launch just called. Their sound system won't be working on the 15th.
> M CA: That's a problem. We need microphones for the speeches.
> W UK: They said they can rent one from another company, but it'll cost us an extra two hundred dollars.
> M CA: We have our own speakers in the storage room, don't we?
> W UK: Yes, from last year's conference. I'll check that they still work.
? What event are the speakers preparing for? | listening.main_idea |
* A product launch
- A conference
- A concert
- A wedding
= Ra mắt sản phẩm.
? What problem does the woman mention? | listening.problem |
* Some equipment will not be available.
- The event has been moved.
- A speaker canceled.
- The venue is too small.
= Hệ thống âm thanh không hoạt động.
? What will the woman do next? | listening.next_action |
* Test some equipment
- Rent a sound system
- Call the venue
- Write a speech
= Kiểm tra loa cũ còn dùng được không.
~ venue, sound system

@f14_p3_09 p=3 d=4 t=technology u=TEST
> M US: Hi, Amy. Have you seen the new video conferencing system in the boardroom?
> W CA: Not yet. Is it easy to use?
> M US: Very. You just press one button to join a call. But I've noticed the sound is a bit quiet.
> W CA: Hmm. I'm meeting with our Tokyo office there tomorrow.
> M US: I'll ask IT to look at it this afternoon.
? What does the man like about the new system? | listening.detail |
* It is simple to operate.
- It was inexpensive.
- It has a large screen.
- It works with phones.
= Bấm một nút là vào cuộc gọi.
? Why does the woman say, "I'm meeting with our Tokyo office there tomorrow"? | listening.implied_meaning | d=5
* She needs the system to work well soon.
- She wants to cancel a meeting.
- She is traveling to Tokyo.
- She has already used the system.
= Cần hệ thống hoạt động tốt cho cuộc họp ngày mai.
? What will the man do this afternoon? | listening.next_action |
* Contact the IT department
- Call the Tokyo office
- Buy new speakers
- Move the meeting
= Nhờ IT kiểm tra.
~ video conferencing, boardroom

@f14_p3_10 p=3 d=4 t=manufacturing u=TEST
> W AU: Thanks for meeting, Ray and Joe. Our customer in Seoul wants to double their order for next month.
> M UK: That's great news. But can we produce that many in time?
> M US: Only if we add a weekend shift. I think some workers would like the overtime.
> W AU: Good. Joe, can you ask your team who's interested?
> M US: I'll send a sign-up sheet around today.
> M UK: And I'll check that we have enough raw materials.
? What news does the woman share? | listening.main_idea |
* A customer wants to order more.
- A factory is closing.
- A shipment was lost.
- A new manager was hired.
= Khách Seoul muốn gấp đôi đơn hàng.
? What does Joe suggest? | listening.suggestion |
* Adding a weekend shift
- Hiring a new team
- Delaying the order
- Buying new machines
= Thêm ca cuối tuần.
? What will Ray do? | listening.next_action |
* Check the supply of materials
- Send a sign-up sheet
- Call the customer
- Work on the weekend
= Kiểm tra nguyên vật liệu.
~ overtime, raw materials

@f14_p3_11 p=3 d=4 t=dining u=TEST
g: Catering Menu
g| Package | Includes | Price per person
g| Basic | Sandwiches, chips | $12
g| Classic | Sandwiches, salad, cookies | $16
g| Deluxe | Hot meal, salad, dessert | $24
g| Premium | Hot meal, salad, dessert, drinks | $30
> M CA: Hi, I'm organizing a lunch for twenty people next Friday. We'd like a hot meal.
> W UK: Sure. Would you like drinks included?
> M CA: No, we have plenty of drinks at the office.
> W UK: All right. And will you need us to set up the food, or will you pick it up?
> M CA: Please deliver and set it up. We'll be in a meeting until noon.
? Look at the graphic. How much will the man pay per person? | listening.graphic | d=4
* $24
- $12
- $16
- $30
= Bữa nóng, không đồ uống → Deluxe 24 đô.
? Why doesn't the man need drinks? | listening.reason |
* The office already has some.
- The meeting is short.
- Drinks are too expensive.
- The guests will bring their own.
= Văn phòng đã có nhiều đồ uống.
? What does the man ask the woman to do? | listening.request |
* Deliver and arrange the food
- Bring extra desserts
- Call him before noon
- Prepare vegetarian meals
= Giao và bày đồ ăn.
~ catering, set up

@f14_p3_12 p=3 d=4 t=transportation u=TEST
g: Train Departures to Brighton
g| Departs | Platform | Status
g| 10:05 | 3 | Canceled
g| 10:20 | 5 | On time
g| 10:35 | 2 | Delayed 15 min
g| 10:50 | 4 | On time
> W US: Excuse me, my train to Brighton at 10:05 was canceled. What's the next one?
> M AU: The next train leaves in about fifteen minutes. It's on time.
> W US: Thank you. Will my ticket still be valid?
> M AU: Yes, any ticket for a canceled train can be used on the next one. You may also ask for a partial refund at the ticket office.
? Look at the graphic. Which platform will the woman most likely go to? | listening.graphic | d=4
* Platform 5
- Platform 3
- Platform 2
- Platform 4
= Chuyến tiếp theo đúng giờ 10:20 → sân ga 5.
? What does the woman ask about? | listening.request |
* Whether her ticket can be used
- Where to buy food
- How long the trip takes
- Whether seats are available
= Vé còn hiệu lực không.
? What does the man say the woman can do at the ticket office? | listening.detail |
* Get some money back
- Buy a new ticket
- Change her seat
- Leave her luggage
= Xin hoàn tiền một phần.
~ platform, partial refund

@f14_p3_13 p=3 d=5 t=office u=TEST
g: Office Supply Prices
g| Item | Brand A | Brand B
g| Copy paper (box) | $28 | $24
g| Ink cartridge | $45 | $52
g| Notebooks (pack) | $12 | $10
g| Pens (box) | $9 | $11
> M UK: Hi, Lina. I'm placing this month's supply order. We've always bought Brand A ink, but Brand B is on sale now.
> W CA: Is it cheaper?
> M UK: No, Brand A is still cheaper for ink. But Brand B is cheaper for paper and notebooks.
> W CA: Then let's buy those two from Brand B and everything else from Brand A.
> M UK: Sounds good. I'll send the order this afternoon.
? What is the man doing? | listening.detail |
* Ordering supplies
- Repairing a printer
- Comparing salaries
- Planning a meeting
= Đặt văn phòng phẩm tháng này.
? Look at the graphic. How much will the company pay for a box of copy paper? | listening.graphic | d=4
* $24
- $28
- $45
- $52
= Giấy mua của Brand B → 24 đô.
? When will the man send the order? | listening.detail |
* This afternoon
- Tomorrow morning
- Next week
- At the end of the month
= Chiều nay.
~ supply order, brand

// Part 4 — 10 talks (implied meaning in talks 1-8, graphics at 9-10)
@f14_p4_01 p=4 d=2 t=travel u=TEST
> W CA: Good morning, everyone, and welcome aboard the Harbor Lights sightseeing cruise. Our trip today will last about two hours. We'll sail past the old lighthouse and the famous Seaview Bridge. Snacks and drinks are available at the counter on the lower deck. For your safety, please stay seated while the boat is turning, and keep children away from the railings.
? Where are the listeners? | listening.location |
* On a boat
- On a bus
- In a museum
- In a restaurant
= Du thuyền ngắm cảnh.
? How long will the trip last? | listening.detail |
* About two hours
- About thirty minutes
- About four hours
- All day
= Khoảng hai giờ.
? Where can listeners buy snacks? | listening.detail |
* On the lower deck
- At the bridge
- At the lighthouse
- On the upper deck
= Quầy ở tầng dưới.
~ sightseeing, deck

@f14_p4_02 p=4 d=3 t=office u=TEST
> M US: Hi, team. I have some news. Starting next Monday, our department will move to the sixth floor so the third floor can be renovated. The move will take place this weekend, so please pack your desks by Friday afternoon. Boxes and labels are in the copy room. I know it's short notice. The movers are only available this weekend.
? What is the speaker announcing? | listening.main_idea |
* An office move
- A new manager
- A holiday party
- A change in hours
= Chuyển phòng ban lên tầng 6.
? What are listeners asked to do by Friday? | listening.request |
* Pack their desks
- Paint the office
- Choose new desks
- Work from home
= Đóng gói bàn làm việc.
? Why does the speaker say, "The movers are only available this weekend"? | listening.implied_meaning | d=5
* To explain why there is little warning
- To complain about the moving company
- To ask for volunteers
- To announce weekend overtime
= Giải thích vì sao báo gấp.
~ renovate, short notice

@f14_p4_03 p=4 d=3 t=retail u=TEST
> W AU: Attention, shoppers. Our customer service desk is now offering free gift wrapping for all purchases over thirty dollars. Just bring your receipt to the desk near the main entrance. And don't forget, our holiday sale ends this Sunday. All toys and games are forty percent off. Thank you for shopping at Brightman's.
? What service is being offered? | listening.detail |
* Gift wrapping
- Home delivery
- Product repairs
- Personal shopping
= Gói quà miễn phí.
? Where is the customer service desk? | listening.location |
* Near the main entrance
- On the second floor
- Next to the toy section
- By the parking lot
= Gần lối vào chính.
? What will happen on Sunday? | listening.detail |
* A sale will end.
- The store will close early.
- New toys will arrive.
- A holiday party will be held.
= Đợt giảm giá kết thúc.
~ gift wrapping, receipt

@f14_p4_04 p=4 d=3 t=health u=TEST
> M UK: Hello, this is a message for Ms. Diane Ford. This is Kyle from Westside Medical Clinic calling to remind you of your appointment with Dr. Patel on Thursday at ten A.M. Please arrive fifteen minutes early to fill out a health form. Also, remember to bring your insurance card. If you need to reschedule, please call us at least twenty-four hours in advance.
? Why is the speaker calling? | listening.purpose |
* To remind a patient of an appointment
- To share test results
- To ask for a payment
- To announce a new doctor
= Nhắc lịch hẹn.
? What should Ms. Ford do on Thursday? | listening.request |
* Arrive early
- Call the clinic
- Bring a friend
- Pay in cash
= Đến sớm 15 phút.
? What does the speaker say about rescheduling? | listening.detail |
* It requires a day's notice.
- It costs a fee.
- It must be done online.
- It is not possible.
= Báo trước 24 giờ.
~ appointment, insurance card

@f14_p4_05 p=4 d=3 t=media u=TEST
> W US: And now for the local news. The Millford City Council voted last night to build a new public swimming pool in Ridge Park. Construction will begin in the spring and is expected to take about a year. The project will be paid for mostly by a state grant. Some residents were worried about losing green space in the park. The council says the pool will take up less than five percent of it.
? What did the city council decide? | listening.main_idea |
* To build a swimming pool
- To close a park
- To raise taxes
- To build a parking lot
= Xây hồ bơi công cộng.
? How will the project mostly be paid for? | listening.detail |
* By a state grant
- By local businesses
- By ticket sales
- By city taxes
= Phần lớn từ trợ cấp của bang.
? Why does the speaker say, "the pool will take up less than five percent of it"? | listening.implied_meaning | d=5
* To respond to a concern from residents
- To explain why the pool is small
- To describe the park's size
- To announce a design change
= Đáp lại lo ngại mất không gian xanh.
~ grant, green space

@f14_p4_06 p=4 d=3 t=hr u=TEST
> M AU: Hello, everyone. I'm Gary from the Human Resources department. Today, I'll explain the new online system for requesting vacation days. You'll log in using your employee number, choose the dates you want, and submit the request. Your manager will receive an e-mail and approve or reject it within three working days. The old paper forms will no longer be accepted after June 1.
? What is the speaker explaining? | listening.main_idea |
* How to request time off
- How to apply for a job
- How to use a new phone
- How to submit expenses
= Hệ thống xin nghỉ phép trực tuyến.
? What will managers receive? | listening.detail |
* An e-mail
- A paper form
- A phone call
- A report
= Quản lý nhận e-mail.
? What will happen after June 1? | listening.detail |
* Paper forms will not be accepted.
- The system will be updated.
- Vacation days will increase.
- Managers will be trained.
= Không nhận đơn giấy nữa.
~ submit, approve

@f14_p4_07 p=4 d=4 t=events u=TEST
> W UK: Good evening, and welcome to the annual Greenfield Science Awards. I'm Rachel Owens, and I'll be your host tonight. We have twelve awards to present, starting with the prize for young researchers. Our guest speaker, Dr. Ian Moore, will give a short talk after the first six awards. Afterward, dinner will be served in the main hall. Please make sure your phones are on silent.
? Who is the speaker? | listening.speaker |
* An event host
- A researcher
- A chef
- A science teacher
= Người dẫn chương trình.
? When will Dr. Moore speak? | listening.detail |
* In the middle of the ceremony
- At the beginning of the event
- After dinner
- At the end of the ceremony
= Sau sáu giải đầu tiên.
? What are listeners asked to do? | listening.request |
* Silence their phones
- Take their seats
- Fill out a survey
- Vote for a winner
= Để điện thoại im lặng.
~ host, ceremony

@f14_p4_08 p=4 d=4 t=finance u=TEST
> M CA: Hi, this is Martin from Coleman Bank. I'm returning your call about the fee on your account. I looked into it, and the charge was a monthly service fee. It applies to accounts with a balance under one thousand dollars. However, since you've been a customer for over ten years, I've decided to remove the fee this time. Your balance is now over a thousand again.
? Why is the speaker calling? | listening.purpose |
* To respond to a question about a charge
- To offer a new credit card
- To announce a change of address
- To request a document
= Trả lời về khoản phí.
? What did the speaker do? | listening.detail |
* He removed a fee.
- He closed an account.
- He opened a savings account.
- He increased a credit limit.
= Miễn phí lần này.
? What does the speaker imply when he says, "Your balance is now over a thousand again"? | listening.implied_meaning | d=5
* The fee will not apply next month.
- The listener should spend more money.
- A mistake was made in the account.
- The listener must visit the bank.
= Số dư trên 1.000 → không bị tính phí.
~ service fee, balance

@f14_p4_09 p=4 d=4 t=office u=TEST
g: Meeting Room Bookings — Friday
g| Time | Room | Team
g| 9:00 | Room A | Sales
g| 11:00 | Room B | Design
g| 1:00 | Room A | Finance
g| 3:00 | Room C | Marketing
> M US: Hi, it's Jonah from the design team. I'm calling about our meeting room booking on Friday. Our clients have asked to meet in the afternoon instead, so we need to change our time. If possible, we'd like the slot right after the finance meeting, in the same room. Could you let me know if that's available? Thanks.
? Why does the speaker want to change the booking? | listening.reason |
* A client asked for a different time.
- The room is too small.
- A team member is sick.
- The projector is broken.
= Khách muốn gặp buổi chiều.
? Look at the graphic. Which room is the speaker's team currently booked in? | listening.graphic | d=4
* Room B
- Room A
- Room C
- Room D
= Đội thiết kế → phòng B lúc 11:00.
? Which room does the speaker want to use? | listening.detail |
* The room the finance team is using
- The largest room
- The room with a projector
- The room next to his office
= "in the same room" với buổi họp tài chính.
~ booking, slot

@f14_p4_10 p=4 d=5 t=marketing u=TEST
g: Social Media Followers
g| Platform | Followers
g| Photogram | 48,000
g| ChatterBox | 31,000
g| VidTube | 22,000
g| LinkNet | 9,000
> W AU: Let's take a look at our social media numbers. Most of our followers are on Photogram, which isn't surprising. But I'm more interested in the platform with the second-largest audience. Its followers grew by sixty percent this year. So, from next month, we'll post on that platform every day. Kevin, can you prepare a posting calendar?
? What is the speaker mainly discussing? | listening.main_idea |
* Social media followers
- A new advertising budget
- Website design
- Customer complaints
= Số lượng người theo dõi.
? Look at the graphic. Which platform will the company post on every day? | listening.graphic | d=4
* ChatterBox
- Photogram
- VidTube
- LinkNet
= Đứng thứ hai → ChatterBox.
? What is Kevin asked to do? | listening.request |
* Create a schedule for posts
- Hire a designer
- Count new followers
- Close an account
= Lên lịch đăng bài.
~ follower, platform
