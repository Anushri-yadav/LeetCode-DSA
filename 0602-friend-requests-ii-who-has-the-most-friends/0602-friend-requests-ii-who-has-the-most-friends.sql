# Write your MySQL query statement below
select c.id as id,count(*) as num
from
(select requester_id as id
from RequestAccepted
union all 
select accepter_id as id
from RequestAccepted) as c
group by id
order by num desc
limit 1
