
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class OfferRepository : IOfferRepository
{
    private readonly ApplicationDbContext _db;

    public OfferRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Offer?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Offers
            .Include(x => x.Application)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Offer>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Offers
            .AsNoTracking()
            .Include(x => x.Application)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Offer offer, CancellationToken cancellationToken)
    {
        _db.Offers.Add(offer);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Offer offer, CancellationToken cancellationToken)
    {
        _db.Offers.Update(offer);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Offer offer, CancellationToken cancellationToken)
    {
        _db.Offers.Remove(offer);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToApprovalsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.OfferApprovals
            .Where(offerApproval =>
                request.ChildIds.Contains(offerApproval.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    offerApproval =>
                        EF.Property<Guid?>(
                            offerApproval,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromApprovalsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.OfferApprovals
            .Where(offerApproval =>
                request.ChildIds.Contains(offerApproval.Id) &&
                EF.Property<Guid?>(
                    offerApproval,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    offerApproval =>
                        EF.Property<Guid?>(
                            offerApproval,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
