package sg;

import it.unimi.dsi.fastutil.BidirectionalIterator;
import it.unimi.dsi.fastutil.doubles.DoubleBidirectionalIterator;
import it.unimi.dsi.fastutil.doubles.DoubleIterator;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleListIterator;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.PrimitiveIterator;
import java.util.PrimitiveIterator.OfDouble;

interface 3н
   extends Iterator,
   PrimitiveIterator,
   OfDouble,
   ObjectIterator,
   BidirectionalIterator,
   DoubleIterator,
   ObjectBidirectionalIterator,
   DoubleBidirectionalIterator,
   ListIterator,
   DoubleListIterator {
   DoubleList func_212435_a();

   boolean forMergedIndexes(ЗХ var1);
}
